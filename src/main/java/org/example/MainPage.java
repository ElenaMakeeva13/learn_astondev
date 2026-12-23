package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import io.qameta.allure.Step;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By geoConfirmButton = By.xpath("//span[contains(@class, 'mm-web-button__label') and text()='Да, верно']");
    private final By blockTitle = By.xpath("//*[contains(text(), 'Самое нужное')]");
    private final By searchTrigger = By.xpath("//div[contains(@class, 'header-search__text') and contains(text(), 'Поиск')]");
    private final By foundService =
            By.xpath("//span[contains(@class, 'mts-search-results-default__item-title') and contains(text(), 'Безлимит на такси')]");

    private WebElement block;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открываем главную страницу mts.ru")
    public void open() {
        driver.get("https://mts.ru");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(blockTitle));
        block = findBlock();
    }

    private WebElement findBlock() {
        List<WebElement> titles = driver.findElements(blockTitle);
        for (WebElement title : titles) {
            List<WebElement> ancestors = title.findElements(By.xpath("ancestor::*"));
            for (WebElement ancestor : ancestors) {
                boolean hasIcons = !ancestor.findElements(
                        By.xpath(".//img | .//*[local-name()='svg']")).isEmpty();
                boolean hasEsim = !ancestor.findElements(
                        By.xpath(".//*[contains(text(), 'Перейти на')]")).isEmpty();
                if (hasIcons && hasEsim) {
                    return ancestor;
                }
            }
        }
        throw new RuntimeException("Не найден контейнер блока «Самое нужное»");
    }

    @Step("Проверяем, что заголовок «Самое нужное» отображается")
    public boolean isBlockTitleDisplayed() {
        for (WebElement title : driver.findElements(blockTitle)) {
            if (title.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    @Step("Получаем список иконок в блоке «Самое нужное»")
    public List<WebElement> getBlockIcons() {
        return block.findElements(By.xpath(".//img | .//*[local-name()='svg']"));
    }

    @Step("Кликаем по карточке «Перейти на eSIM»")
    public void clickEsimCard() {
        List<WebElement> candidates = block.findElements(
                By.xpath(".//*[contains(text(), 'Перейти на') or contains(text(), 'eSIM')]"));
        WebElement target = null;
        for (WebElement candidate : candidates) {
            String text = candidate.getText();
            if (text.contains("eSIM") && text.contains("Перейти") && candidate.isDisplayed()) {
                target = candidate; // последний видимый вариант — самый внутренний элемент карточки
            }
        }
        if (target == null) {
            throw new RuntimeException("Видимая карточка «Перейти на eSIM» не найдена");
        }

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", target);
        Actions actions = new Actions(driver);
        actions.moveToElement(target).click().build().perform();
    }

    @Step("Вводим запрос в строку поиска")
    public void searchFor(String text) throws InterruptedException {
        List<WebElement> confirm = driver.findElements(geoConfirmButton);
        if (!confirm.isEmpty() && confirm.get(0).isDisplayed()) {
            confirm.get(0).click();
            Thread.sleep(1000);
        }

        driver.findElement(searchTrigger).click();
        Thread.sleep(2000);

        driver.switchTo().activeElement().sendKeys(text);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        Thread.sleep(3000);
    }

    @Step("Проверяем, что услуга найдена в результатах")
    public boolean isServiceFound() {
        List<WebElement> results = driver.findElements(foundService);
        return !results.isEmpty() && results.get(0).isDisplayed();
    }

    @Step("Ждём появления страницы eSIM")
    public boolean waitForEsimPage() {
        long end = System.currentTimeMillis() + 10000;
        while (System.currentTimeMillis() < end) {
            for (String handle : driver.getWindowHandles()) {
                driver.switchTo().window(handle);
                String url = driver.getCurrentUrl();
                if (url != null && url.toLowerCase().contains("esim")) {
                    return true;
                }
            }
        }
        return false;
    }
}
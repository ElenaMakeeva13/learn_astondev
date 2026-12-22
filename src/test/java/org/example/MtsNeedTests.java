package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsNeedTests {

    ChromeDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.mts.ru");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void searchTest() {
        try {
            WebElement cityButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(., 'Да, верно')]")));
            cityButton.click();
        } catch (Exception ignored) {
        }

        try {
            WebElement cookieButton = driver.findElement(
                    By.xpath("//button[contains(., 'Принять')]"));
            cookieButton.click();
        } catch (Exception ignored) {
        }

        WebElement searchArea = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("div.header-search__text")));
        searchArea.click();

        WebElement input = null;
        try {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("mts-search-widget input")));
        } catch (Exception ignored) {
        }

        if (input != null) {
            input.sendKeys("Безлимиты");
            input.sendKeys(Keys.ENTER);
        } else {
            WebElement active = driver.switchTo().activeElement();
            active.sendKeys("Безлимиты");
            active.sendKeys(Keys.ENTER);
        }

        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(translate(text(), 'БЕЗЛИМИТ', 'безлимит'), 'безлимит')]")));
        Assertions.assertTrue(result.isDisplayed(), "Результаты поиска не отображаются");
    }
}
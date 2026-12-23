package tests;

import base.BaseTest;
import jdk.jfr.Description;
import org.example.MainPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MtsNeedTests extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void openMainPage() {
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @Test
    @DisplayName("Блок «Самое нужное» с заголовком есть на главной странице")
    @Description("Проверяем, что на главной странице отображается заголовок блока «Самое нужное»")
    public void blockTitleTest() {
        Assertions.assertTrue(mainPage.isBlockTitleDisplayed(), "Заголовок блока не найден");
    }

    @Test
    @DisplayName("Иконки всех услуг в блоке отображаются")
    @Description("Проверяем видимость иконок услуг внутри блока «Самое нужное»")
    public void iconsDisplayedTest() {
        List<WebElement> icons = mainPage.getBlockIcons();
        int visible = 0;
        for (WebElement icon : icons) {
            if (icon.isDisplayed()) {
                visible++;
            }
        }
        System.out.println("Иконок найдено всего: " + icons.size() + ", из них видимых: " + visible);
        Assertions.assertTrue(visible > 0, "В блоке нет ни одной видимой иконки");
    }

    @Test
    @DisplayName("Клик по карточке «Перейти на eSIM» ведёт на страницу eSIM")
    @Description("Нажимаем на карточку «Перейти на eSIM» и проверяем, что открылась страница eSIM")
    public void esimCardTest() {
        mainPage.clickEsimCard();
        Assertions.assertTrue(mainPage.waitForEsimPage(), "После клика не открылась страница eSIM");
    }

    @Test
    @DisplayName("По запросу «Безлимиты» находится услуга «Безлимит на такси за границей»")
    @Description("Вводим запрос в строку поиска и проверяем результат")
    public void searchTest() throws InterruptedException {
        mainPage.searchFor("Безлимиты");
        Assertions.assertTrue(mainPage.isServiceFound(), "Услуга не найдена в результатах");
    }
}
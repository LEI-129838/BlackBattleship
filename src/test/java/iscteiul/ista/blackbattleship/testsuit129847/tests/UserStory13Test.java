package iscteiul.ista.blackbattleship.testsuit129847.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuit129847.pages.UserStory13Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar a US13 (loja virtual).
 */
public class UserStory13Test {

    private UserStory13Page userStory13Page;

    /**
     * Configura o tamanho da janela do Selenide e regista o listener do Allure Report.
     */
    @BeforeAll
    public static void globalSetUp() {
        Configuration.browserSize = "1425x794";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Abre a página da loja virtual e inicializa a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        userStory13Page = open("https://papergames.io/en/shop", UserStory13Page.class);
        userStory13Page.closeCookiePopupIfPresent();
    }

    /**
     * Testa a presença dos elementos principais da loja (moedas virtuais e monsters/avatares).
     */
    @Test
    @Description("US13 - Explorar loja virtual e validar elementos de moedas e monsters")
    void exploreShopItemsVisible() {
        userStory13Page.verifyCoinsVisible();
        userStory13Page.verifyMonstersVisible();
        assertTrue(userStory13Page.isOnShopSection(),
                "O utilizador deveria permanecer na secção de loja em papergames.io/en/shop.");
    }

    /**
     * Testa a navegação da loja virtual para a secção de Emojis.
     */
    @Test
    @Description("US13 - Navegar para a secção de Emojis na loja virtual")
    void navigateToEmojisSection() {
        userStory13Page.openEmojisSection();
        assertTrue(userStory13Page.isOnShopSubSection("/emojis"),
                "O utilizador deveria navegar para /en/shop/emojis.");
    }

    /**
     * Testa a navegação da loja virtual para a secção de Boosters.
     */
    @Test
    @Description("US13 - Navegar para a secção de Boosters na loja virtual")
    void navigateToBoostersSection() {
        userStory13Page.openBoostersSection();
        assertTrue(userStory13Page.isOnShopSubSection("/boosters"),
                "O utilizador deveria navegar para /en/shop/boosters.");
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
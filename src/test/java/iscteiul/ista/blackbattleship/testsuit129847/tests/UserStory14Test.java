package iscteiul.ista.blackbattleship.testsuit129847.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuit129847.pages.UserStory14Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar a US14 (selecionar Battleship a partir de /en/).
 */
public class UserStory14Test {

    private UserStory14Page userStory14Page;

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
     * Abre a página inicial em /en/ e inicializa a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        userStory14Page = open("https://papergames.io/en/", UserStory14Page.class);
        userStory14Page.closeCookiePopupIfPresent();
    }

    /**
     * Testa a visualização do cartão do Battleship na home e a navegação para /en/battleship.
     */
    @Test
    @Description("US14 - Aceder a /en/ e selecionar o jogo Battleship para chegar a /en/battleship")
    void navigateToBattleshipFromHome() {
        userStory14Page.verifyBattleshipThumbnailVisible();
        userStory14Page.selectBattleshipGame();

        assertTrue(userStory14Page.isOnBattleshipPage(),
                "O URL deveria encaminhar para /en/battleship após selecionar o jogo.");
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
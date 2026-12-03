package iscteiul.ista.blackbattleship.testsuit129847.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuit129847.pages.UserStory15Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar a US15 (registo de atualizações em /en/changelog).
 */
public class UserStory15Test {

    private UserStory15Page userStory15Page;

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
     * Abre a página de changelog e inicializa a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        userStory15Page = open("https://papergames.io/en/changelog", UserStory15Page.class);
        userStory15Page.closeCookiePopupIfPresent();
    }

    /**
     * Testa se a página de changelog carrega e apresenta versões e novidades/melhorias listadas.
     */
    @Test
    @Description("US15 - Consultar /en/changelog e validar que o registo de atualizações é apresentado")
    void viewChangelogUpdates() {
        userStory15Page.verifyChangelogHeadingVisible();
        userStory15Page.verifyUpdatesAreListed();
        assertTrue(userStory15Page.isOnChangelogPage(),
                "O utilizador deveria estar na página /en/changelog em papergames.io.");
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
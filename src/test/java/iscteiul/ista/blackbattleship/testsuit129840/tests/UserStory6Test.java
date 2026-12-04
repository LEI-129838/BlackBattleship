package iscteiul.ista.blackbattleship.testsuit129840.tests;

import iscteiul.ista.blackbattleship.testsuit129840.pages.UserStory6Page;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para a US06 ({@code UserStoryTest6}).
 */
class UserStory6Test {

    private UserStory6Page userStory6Page;

    /**
     * Configura o browser e o timeout global do Selenide.
     */
    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
    }

    /**
     * Inicializa {@link UserStory6Page} via Page Factory antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        userStory6Page = page(UserStory6Page.class);
    }

    /**
     * Encerra a sessão do WebDriver após o teste.
     */
    @AfterEach
    void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    /**
     * Executa o fluxo da US06 para abrir definições e selecionar opções personalizadas.
     */
    @Test
    @DisplayName("US06 - Selenide - UserStoryTest6")
    void userStoryTest6() {
        userStory6Page.openPage(1461, 885);
        assertTrue(userStory6Page.isOnBattleshipPage(), "Deveria abrir /en/battleship.");

        userStory6Page.openSettings();
        userStory6Page.clickCustomOptions();
        assertTrue(userStory6Page.isOnBattleshipPage(), "Deveria permanecer em /en/battleship.");
    }
}

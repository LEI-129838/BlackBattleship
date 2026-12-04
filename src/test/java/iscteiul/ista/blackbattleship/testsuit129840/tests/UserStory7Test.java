package iscteiul.ista.blackbattleship.testsuit129840.tests;


import iscteiul.ista.blackbattleship.testsuit129840.pages.UserStory7Page;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para a US07 ({@code UserStoryTest7}).
 */
class UserStory7Test {

    private UserStory7Page userStory7Page;

    /**
     * Configura o browser e o timeout global do Selenide.
     */
    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
    }

    /**
     * Inicializa {@link UserStory7Page} via Page Factory antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        userStory7Page = page(UserStory7Page.class);
    }

    /**
     * Encerra a sessão do WebDriver após o teste.
     */
    @AfterEach
    void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    /**
     * Executa o fluxo da US07 para iniciar o modo com amigo / convite privado.
     */
    @Test
    @DisplayName("US07 - Selenide - UserStoryTest7")
    void userStoryTest7() {
        userStory7Page.openPage(1461, 885);
        assertTrue(userStory7Page.isOnBattleshipPage(), "Deveria abrir /en/battleship.");

        userStory7Page.clickPlayWithFriend();
        assertNotNull(WebDriverRunner.url(), "O URL deve manter-se válido após clicar em Play with Friend.");
    }
}

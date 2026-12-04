package iscteiul.ista.blackbattleship.testsuit129840.tests;

import iscteiul.ista.blackbattleship.testsuit129840.pages.UserStory5Page;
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
 * Teste JUnit com Selenide para a US05 ({@code UserStoryTest5}).
 */
class UserStory5Test {

    private UserStory5Page userStory5Page;

    /**
     * Configura o browser e o timeout global do Selenide.
     */
    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
    }

    /**
     * Inicializa {@link UserStory5Page} via Page Factory antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        userStory5Page = page(UserStory5Page.class);
    }

    /**
     * Encerra a sessão do WebDriver após o teste.
     */
    @AfterEach
    void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    /**
     * Executa o fluxo da US05 para aceder à grelha/preparação contra o robot.
     */
    @Test
    @DisplayName("US05 - Selenide - UserStoryTest5")
    void userStoryTest5() {
        userStory5Page.openPage(1461, 885);
        assertTrue(userStory5Page.isOnBattleshipPage(), "Deveria abrir /en/battleship.");

        userStory5Page.clickPlayVsRobot();
        assertNotNull(WebDriverRunner.getWebDriver().getTitle(), "O título da página deve manter-se acessível.");
    }
}
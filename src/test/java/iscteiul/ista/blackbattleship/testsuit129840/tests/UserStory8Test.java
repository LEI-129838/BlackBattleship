package iscteiul.ista.blackbattleship.testsuit129840.tests;

import iscteiul.ista.blackbattleship.testsuit129840.pages.UserStory8Page;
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
 * Teste JUnit com Selenide para a US08 ({@code UserStoryTest8}).
 */
class UserStory8Test {

    private UserStory8Page userStory8Page;

    /**
     * Configura o browser e o timeout global do Selenide.
     */
    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
    }

    /**
     * Inicializa {@link UserStory8Page} via Page Factory antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        userStory8Page = page(UserStory8Page.class);
    }

    /**
     * Encerra a sessão do WebDriver após o teste.
     */
    @AfterEach
    void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    /**
     * Executa o fluxo da US08 para iniciar o jogo contra o robot e disparar numa célula.
     */
    @Test
    @DisplayName("US08 - Selenide - UserStoryTest8")
    void userStoryTest8() {
        userStory8Page.openPage(1340, 695);
        assertTrue(userStory8Page.isOnBattleshipPage(), "Deveria abrir /en/battleship.");

        userStory8Page.clickPlayVsRobot();
        userStory8Page.fireAtEnemyCell();
        assertTrue(userStory8Page.isOnBattleshipPage(), "A partida deve manter-se ativa após o disparo.");
    }
}
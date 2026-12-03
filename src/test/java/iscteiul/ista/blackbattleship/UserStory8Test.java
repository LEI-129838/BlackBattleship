package iscteiul.ista.blackbattleship;

import iscteiul.ista.blackbattleship.testsuit129840.userstory.UserStory8;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit para o cenário {@code UserStoryTest8} (US08: disparar sobre a grelha adversária).
 */
class UserStory8Test {

    private WebDriver driver;
    private UserStory8 page;

    /**
     * Inicializa o {@link WebDriver} e a instância de {@link UserStory8}.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory8(driver, Duration.ofSeconds(10), 600L);
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa os passos gravados em {@code UserStoryTest8} para iniciar jogo e disparar na grelha.
     */
    @Test
    @DisplayName("US08 - UserStoryTest8")
    void userStoryTest8() {
        page.openPage(1340, 695);
        assertTrue(page.isOnBattleshipPage(), "Deveria abrir a página /en/battleship.");

        page.clickPlayVsRobot();
        page.fireAtCell();
        assertTrue(page.isOnBattleshipPage(), "A partida deve manter-se ativa após o disparo.");
    }
}
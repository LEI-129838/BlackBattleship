package iscteiul.ista.blackbattleship;

import iscteiul.ista.blackbattleship.testsuit129840.userstory.UserStory5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit para o cenário {@code UserStoryTest5} (US05: posicionar manualmente os navios na grelha).
 */
class UserStory5Test {

    private WebDriver driver;
    private UserStory5 page;

    /**
     * Inicializa o {@link WebDriver} e a instância de {@link UserStory5}.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory5(driver, Duration.ofSeconds(10), 600L);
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
     * Executa os passos gravados em {@code UserStoryTest5} para aceder ao fluxo da partida/grelha.
     */
    @Test
    @DisplayName("US05 - UserStoryTest5")
    void userStoryTest5() {
        page.openPage(1461, 885);
        assertTrue(page.isOnBattleshipPage(), "Deveria abrir a página /en/battleship.");

        page.clickPlayVsRobot();
        assertNotNull(driver.getTitle(), "O título da página deve manter-se disponível após o clique.");
    }
}
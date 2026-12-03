package iscteiul.ista.blackbattleship;

import iscteiul.ista.blackbattleship.testsuit129840.userstory.UserStory6;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit para o cenário {@code UserStoryTest6} (US06: editar as opções de jogo antes de iniciar).
 */
class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /**
     * Inicializa o {@link WebDriver} e a instância de {@link UserStory6}.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory6(driver, Duration.ofSeconds(10), 600L);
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
     * Executa os passos gravados em {@code UserStoryTest6} para abrir definições e opções personalizadas.
     */
    @Test
    @DisplayName("US06 - UserStoryTest6")
    void userStoryTest6() {
        page.openPage(1461, 885);
        assertTrue(page.isOnBattleshipPage(), "Deveria abrir a página /en/battleship.");

        page.openSettings();
        page.clickCustomOptions();
        assertTrue(page.isOnBattleshipPage(), "Deveria permanecer na página /en/battleship nas opções.");
    }
}
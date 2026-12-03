package iscteiul.ista.blackbattleship;

import iscteiul.ista.blackbattleship.testsuit129840.userstory.UserStory7;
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
 * Teste JUnit para o cenário {@code UserStoryTest7} (US07: ligação de convite privada).
 */
class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    /**
     * Inicializa o {@link WebDriver} e a instância de {@link UserStory7}.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory7(driver, Duration.ofSeconds(10), 600L);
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
     * Executa os passos gravados em {@code UserStoryTest7} para aceder à opção de jogar com amigo.
     */
    @Test
    @DisplayName("US07 - UserStoryTest7")
    void userStoryTest7() {
        page.openPage(1461, 885);
        assertTrue(page.isOnBattleshipPage(), "Deveria abrir a página /en/battleship.");

        page.clickPlayWithFriend();
        assertNotNull(driver.getCurrentUrl(), "O URL deve manter-se válido após clicar em Play with Friend.");
    }
}
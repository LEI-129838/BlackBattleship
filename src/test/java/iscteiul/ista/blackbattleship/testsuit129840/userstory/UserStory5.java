package iscteiul.ista.blackbattleship.testsuit129840.userstory;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a User Story 05 ({@code UserStoryTest5}): posicionar manualmente os navios
 * na grelha antes de a partida começar em {@code papergames.io/en/battleship}.
 */
public class UserStory5 {

    /** URL da página do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador CSS do botão "Play vs Robot" para entrar no fluxo de preparação/grelha. */
    private static final String PLAY_VS_ROBOT_FRONT_CSS = ".w-100:nth-child(2) > .btn > .front";

    /** Localizador XPath de apoio para o botão "Play vs Robot". */
    private static final String PLAY_VS_ROBOT_FRONT_XPATH = "//app-juicy-button[2]/button/span[2]";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final long humanDelayMs;

    /**
     * Constrói o Page Object com timeout explícito de 10 segundos e pausa humana de 600 ms.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory5(WebDriver driver) {
        this(driver, Duration.ofSeconds(10), 600L);
    }

    /**
     * Constrói o Page Object com tempos de espera configuráveis.
     *
     * @param driver       instância ativa do {@link WebDriver}
     * @param timeout      tempo máximo de espera explícita
     * @param humanDelayMs pausa em milissegundos entre ações
     */
    public UserStory5(WebDriver driver, Duration timeout, long humanDelayMs) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
        this.humanDelayMs = humanDelayMs;
    }

    /**
     * Abre a página do Battleship e ajusta as dimensões da janela.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     */
    public void openPage(int width, int height) {
        driver.get(BATTLESHIP_URL);
        driver.manage().window().setSize(new Dimension(width, height));
        waitForPageReady();
        pauseHuman();
    }

    /**
     * Clica em "Play vs Robot" para iniciar a preparação da partida e aceder à grelha.
     */
    public void clickPlayVsRobot() {
        WebElement button;
        try {
            button = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(PLAY_VS_ROBOT_FRONT_CSS)));
        } catch (Exception ignored) {
            button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(PLAY_VS_ROBOT_FRONT_XPATH)));
        }
        button.click();
        pauseHuman();
    }

    /**
     * Verifica se o navegador se encontra na rota {@code /en/battleship}.
     *
     * @return {@code true} se o URL contiver {@code /en/battleship}
     */
    public boolean isOnBattleshipPage() {
        wait.until(ExpectedConditions.urlContains("/en/battleship"));
        return driver.getCurrentUrl().contains("/en/battleship");
    }

    private void waitForPageReady() {
        wait.until(webDriver -> "complete".equals(
                ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
        ));
    }

    private void pauseHuman() {
        if (humanDelayMs <= 0) {
            return;
        }
        try {
            Thread.sleep(humanDelayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
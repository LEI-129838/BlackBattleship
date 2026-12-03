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
 * Page Object para a User Story 07 ({@code UserStoryTest7}): criar e copiar uma ligação (link)
 * de convite privada para desafiar um colega do grupo.
 */
public class UserStory7 {

    /** URL da página do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador CSS do botão "Play with Friend". */
    private static final String PLAY_WITH_FRIEND_CSS = ".pg-card > .w-100:nth-child(1) .flex-grow-1";

    /** Localizador XPath do botão "Play with Friend". */
    private static final String PLAY_WITH_FRIEND_XPATH = "//app-juicy-button/button/span[2]/span";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final long humanDelayMs;

    /**
     * Constrói o Page Object com timeout explícito de 10 segundos e pausa humana de 600 ms.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory7(WebDriver driver) {
        this(driver, Duration.ofSeconds(10), 600L);
    }

    /**
     * Constrói o Page Object com tempos de espera configuráveis.
     *
     * @param driver       instância ativa do {@link WebDriver}
     * @param timeout      tempo máximo de espera explícita
     * @param humanDelayMs pausa em milissegundos entre ações
     */
    public UserStory7(WebDriver driver, Duration timeout, long humanDelayMs) {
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
     * Clica em "Play with Friend" para iniciar o fluxo de convite privado.
     */
    public void clickPlayWithFriend() {
        WebElement button;
        try {
            button = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(PLAY_WITH_FRIEND_CSS)));
        } catch (Exception ignored) {
            button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(PLAY_WITH_FRIEND_XPATH)));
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
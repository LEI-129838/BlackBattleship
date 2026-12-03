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
 * Page Object para a User Story 06 ({@code UserStoryTest6}): editar as opções de jogo
 * antes de iniciar a partida para variar a duração do jogo.
 */
public class UserStory6 {

    /** URL da página do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador CSS do botão de definições. */
    private static final String SETTINGS_BUTTON_CSS = ".cdk-focused > .mat-mdc-button-touch-target";

    /** Localizador XPath do botão de definições. */
    private static final String SETTINGS_BUTTON_XPATH = "//app-juicy-button[2]/button/span[2]/button/span[3]";

    /** Localizador CSS do botão "Custom options". */
    private static final String CUSTOM_OPTIONS_BUTTON_CSS = ".btn-sm:nth-child(2)";

    /** Localizador XPath do botão "Custom options". */
    private static final String CUSTOM_OPTIONS_BUTTON_XPATH =
            "//mat-dialog-container[@id='mat-mdc-dialog-serverApp0']/div/div/app-game-settings-dialog/form/app-dialog-layout/div/section/div/div/div[2]/div[4]/button[2]";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final long humanDelayMs;

    /**
     * Constrói o Page Object com timeout explícito de 10 segundos e pausa humana de 600 ms.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory6(WebDriver driver) {
        this(driver, Duration.ofSeconds(10), 600L);
    }

    /**
     * Constrói o Page Object com tempos de espera configuráveis.
     *
     * @param driver       instância ativa do {@link WebDriver}
     * @param timeout      tempo máximo de espera explícita
     * @param humanDelayMs pausa em milissegundos entre ações
     */
    public UserStory6(WebDriver driver, Duration timeout, long humanDelayMs) {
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
     * Abre as definições do jogo.
     */
    public void openSettings() {
        WebElement button = clickWithFallback(
                By.cssSelector(SETTINGS_BUTTON_CSS),
                By.xpath(SETTINGS_BUTTON_XPATH)
        );
        button.click();
        pauseHuman();
    }

    /**
     * Clica na opção "Custom options" para aceder às definições personalizadas da partida.
     */
    public void clickCustomOptions() {
        WebElement button = clickWithFallback(
                By.cssSelector(CUSTOM_OPTIONS_BUTTON_CSS),
                By.xpath(CUSTOM_OPTIONS_BUTTON_XPATH)
        );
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

    private WebElement clickWithFallback(By primary, By fallback) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(primary));
        } catch (Exception ignored) {
            return wait.until(ExpectedConditions.elementToBeClickable(fallback));
        }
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
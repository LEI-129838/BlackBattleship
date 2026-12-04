package iscteiul.ista.blackbattleship.testsuit129840.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide (Page Factory) para a US08 ({@code UserStoryTest8}):
 * disparar sobre células da grelha adversária e visualizar o feedback.
 */
public class UserStory8Page {

    /** URL base do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs Robot" para iniciar a partida. */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotLabelBtn;

    /** Célula alvo na grelha da IA (linha 6, coluna 3) registada no cenário. */
    private final SelenideElement enemyBoardCell = $("[id^='board_ai-'] > tr:nth-child(6) > td:nth-child(3)");

    /** Elemento alvo/feedback na grelha. */
    private final SelenideElement targetFeedback = $(".target");

    /**
     * Abre a página do Battleship e ajusta as dimensões da janela.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     */
    public void openPage(int width, int height) {
        open(BATTLESHIP_URL);
        WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
        Selenide.sleep(500L);
    }

    /**
     * Inicia a partida contra o robot.
     */
    public void clickPlayVsRobot() {
        playVsRobotLabelBtn.shouldBe(visible).shouldBe(clickable, Duration.ofSeconds(10)).click();
        Selenide.sleep(600L);
    }

    /**
     * Dispara sobre a célula da grelha adversária definida no cenário gravado.
     */
    public void fireAtEnemyCell() {
        enemyBoardCell.shouldBe(visible).shouldBe(clickable, Duration.ofSeconds(10)).click();
        Selenide.sleep(600L);
    }

    /**
     * Verifica se o navegador se encontra na rota {@code /en/battleship}.
     *
     * @return {@code true} se o URL contiver {@code /en/battleship}
     */
    public boolean isOnBattleshipPage() {
        return WebDriverRunner.url().contains("/en/battleship");
    }

    /**
     * Indica se existe algum elemento {@code .target} presente na grelha.
     *
     * @return {@code true} se existir elemento com a classe {@code target}
     */
    public boolean hasTargetFeedback() {
        return targetFeedback.exists();
    }
}
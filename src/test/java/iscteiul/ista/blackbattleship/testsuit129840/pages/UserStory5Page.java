package iscteiul.ista.blackbattleship.testsuit129840.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide (Page Factory) para a US05 ({@code UserStoryTest5}):
 * posicionar manualmente os navios na grelha antes de a partida começar.
 */
public class UserStory5Page {

    /** URL base do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs Robot" para entrar no fluxo de preparação/grelha. */
    @FindBy(css = ".w-100:nth-child(2) > .btn > .front")
    private SelenideElement playVsRobotFrontBtn;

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
     * Clica em "Play vs Robot" para iniciar a preparação da partida e aceder à grelha.
     */
    public void clickPlayVsRobot() {
        playVsRobotFrontBtn.shouldBe(visible).shouldBe(clickable, Duration.ofSeconds(10)).click();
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
}

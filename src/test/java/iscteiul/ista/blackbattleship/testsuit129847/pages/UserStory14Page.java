package iscteiul.ista.blackbattleship.testsuit129847.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class em Selenide para a US14 (aceder a /en/ e selecionar o jogo Battleship para chegar a /en/battleship).
 * Utiliza Page Factory com {@link SelenideElement} para encapsular elementos da página.
 */
public class UserStory14Page {

    /**
     * Botão para rejeitar o banner de consentimento de cookies, quando presente.
     */
    @FindBy(css = ".fc-cta-do-not-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    /**
     * Miniatura/imagem do jogo Battleship na página inicial.
     */
    @FindBy(css = "img[alt='Battleship']")
    private SelenideElement battleshipThumbnail;

    /**
     * Link/âncora que envolve o cartão ou imagem do jogo Battleship.
     */
    @FindBy(xpath = "//img[@alt='Battleship']/ancestor::a[1]")
    private SelenideElement battleshipLink;

    /**
     * Fecha o pop-up de consentimento de cookies caso apareça no ecrã.
     */
    public void closeCookiePopupIfPresent() {
        try {
            cookieConsentButton.shouldBe(Condition.clickable, Duration.ofSeconds(4)).click();
        } catch (Throwable ignored) {
            // Ignora caso o banner de cookies não apareça nesta sessão
        }
    }

    /**
     * Verifica se a miniatura do jogo Battleship está visível na página inicial.
     */
    public void verifyBattleshipThumbnailVisible() {
        battleshipThumbnail.shouldBe(Condition.visible, Duration.ofSeconds(10));
    }

    /**
     * Seleciona o jogo Battleship para navegar até à respetiva página.
     */
    public void selectBattleshipGame() {
        battleshipThumbnail.shouldBe(Condition.visible, Duration.ofSeconds(10));
        if (battleshipLink.exists()) {
            battleshipLink.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
        } else {
            battleshipThumbnail.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
        }
    }

    /**
     * Verifica se o utilizador chegou à página do jogo Battleship.
     *
     * @return {@code true} se o URL atual contiver {@code papergames.io} e {@code /battleship}
     */
    public boolean isOnBattleshipPage() {
        String currentUrl = url();
        return currentUrl != null && currentUrl.contains("papergames.io") && currentUrl.contains("/battleship");
    }
}
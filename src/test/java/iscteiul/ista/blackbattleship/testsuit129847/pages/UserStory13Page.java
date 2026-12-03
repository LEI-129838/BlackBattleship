package iscteiul.ista.blackbattleship.testsuit129847.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class em Selenide para a US13 (explorar a loja virtual: avatares/monstros, emojis, boosters e moedas virtuais).
 * Utiliza Page Factory com {@link SelenideElement} para encapsular elementos da página.
 */
public class UserStory13Page {

    /**
     * Botão para rejeitar o banner de consentimento de cookies, quando presente.
     */
    @FindBy(css = ".fc-cta-do-not-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    /**
     * Ícone de moedas virtuais na loja.
     */
    @FindBy(css = "img[alt='Coins']")
    private SelenideElement coinsIcon;

    /**
     * Imagem/secção de Monsters (avatares/monstros) na loja.
     */
    @FindBy(css = "img[alt='Monsters']")
    private SelenideElement monstersIcon;

    /**
     * Link/botão para a secção de Emojis na loja.
     */
    @FindBy(css = "a[href='/en/shop/emojis']")
    private SelenideElement emojisLink;

    /**
     * Link/botão para a secção de Boosters na loja.
     */
    @FindBy(css = "a[href='/en/shop/boosters']")
    private SelenideElement boostersLink;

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
     * Verifica se o ícone das moedas virtuais está visível na loja.
     */
    public void verifyCoinsVisible() {
        coinsIcon.shouldBe(Condition.visible, Duration.ofSeconds(10));
    }

    /**
     * Clica no elemento das moedas virtuais, caso seja interativo.
     */
    public void clickCoins() {
        coinsIcon.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
    }

    /**
     * Verifica se o elemento de Monsters (avatares/monstros) está visível na loja.
     */
    public void verifyMonstersVisible() {
        monstersIcon.shouldBe(Condition.visible, Duration.ofSeconds(10));
    }

    /**
     * Verifica se o link de Emojis está visível e clica para abrir a secção.
     */
    public void openEmojisSection() {
        emojisLink.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
    }

    /**
     * Verifica se o link de Boosters está visível e clica para abrir a secção.
     */
    public void openBoostersSection() {
        boostersLink.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
    }

    /**
     * Verifica se a navegação se mantém na loja virtual do domínio esperado.
     *
     * @return {@code true} se o URL atual contiver {@code papergames.io} e {@code /shop}
     */
    public boolean isOnShopSection() {
        String currentUrl = url();
        return currentUrl != null && currentUrl.contains("papergames.io") && currentUrl.contains("/shop");
    }

    /**
     * Verifica se o URL atual corresponde a uma sub-rota esperada da loja.
     *
     * @param pathSegment segmento de caminho esperado (ex.: {@code /emojis} ou {@code /boosters})
     * @return {@code true} se o URL atual contiver o segmento indicado
     */
    public boolean isOnShopSubSection(String pathSegment) {
        String currentUrl = url();
        return currentUrl != null && currentUrl.contains("/shop" + pathSegment);
    }
}
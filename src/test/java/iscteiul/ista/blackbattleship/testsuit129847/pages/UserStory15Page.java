package iscteiul.ista.blackbattleship.testsuit129847.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class em Selenide para a US15 (consultar /en/changelog e validar o registo de atualizações).
 * Utiliza Page Factory com {@link SelenideElement} e {@link ElementsCollection} para encapsular elementos da página.
 */
public class UserStory15Page {

    /**
     * Botão para rejeitar o banner de consentimento de cookies, quando presente.
     */
    @FindBy(css = ".fc-cta-do-not-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    /**
     * Título principal da página de changelog.
     */
    @FindBy(css = "h1#changelog")
    private SelenideElement changelogHeading;

    /**
     * Cabeçalhos de versão (ex.: 6.15.0, 6.14.0...) listados na página.
     */
    @FindBy(css = "h2")
    private ElementsCollection versionHeadings;

    /**
     * Itens de alterações (features, bug fixes, etc.) listados no changelog.
     */
    @FindBy(css = "ul li")
    private ElementsCollection changeItems;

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
     * Verifica se o título principal "Changelog" está visível.
     */
    public void verifyChangelogHeadingVisible() {
        changelogHeading.shouldBe(Condition.visible, Duration.ofSeconds(10))
                .shouldHave(Condition.partialText("Changelog"));
    }

    /**
     * Verifica se existem versões e entradas de alterações visíveis no changelog.
     */
    public void verifyUpdatesAreListed() {
        versionHeadings.shouldHave(sizeGreaterThan(0), Duration.ofSeconds(10));
        changeItems.shouldHave(sizeGreaterThan(0), Duration.ofSeconds(10));
    }

    /**
     * Verifica se o URL atual corresponde à página de changelog do domínio esperado.
     *
     * @return {@code true} se o URL atual contiver {@code papergames.io} e {@code /changelog}
     */
    public boolean isOnChangelogPage() {
        String currentUrl = url();
        return currentUrl != null && currentUrl.contains("papergames.io") && currentUrl.contains("/changelog");
    }
}
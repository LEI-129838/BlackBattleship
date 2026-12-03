package iscteiul.ista.blackbattleship.testsuit129847.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class em Selenide para a US16 (páginas legais: Termos e Condições e Política de Privacidade).
 * Utiliza Page Factory com {@link SelenideElement} e {@link ElementsCollection} para encapsular elementos da página.
 */
public class UserStory16Page {

    /**
     * Botão para rejeitar o banner de consentimento de cookies, quando presente.
     */
    @FindBy(css = ".fc-cta-do-not-consent > .fc-button-label")
    private SelenideElement cookieConsentButton;

    /**
     * Contentor principal do documento legal.
     */
    @FindBy(css = ".container-medium")
    private SelenideElement legalContentContainer;

    /**
     * Título principal (h1) da página legal atual.
     */
    @FindBy(css = ".container-medium h1")
    private SelenideElement pageHeading;

    /**
     * Secções (h2) presentes no documento legal.
     */
    @FindBy(css = ".container-medium h2")
    private ElementsCollection sectionHeadings;

    /**
     * Link interno para a Política de Privacidade dentro dos Termos e Condições.
     */
    @FindBy(css = "a[href='/en/blog/privacy-policy']")
    private SelenideElement privacyPolicyLink;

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
     * Verifica se o título principal da página legal está visível e contém o texto esperado.
     *
     * @param expectedTitle texto esperado no cabeçalho principal (ex.: "Terms and Conditions" ou "Privacy Policy")
     */
    public void verifyHeadingContains(String expectedTitle) {
        legalContentContainer.shouldBe(Condition.visible, Duration.ofSeconds(10));
        pageHeading.shouldBe(Condition.visible, Duration.ofSeconds(10))
                .shouldHave(Condition.partialText(expectedTitle));
    }

    /**
     * Verifica se o documento legal apresenta várias secções estruturadas (h2).
     */
    public void verifyLegalSectionsPresent() {
        sectionHeadings.shouldHave(sizeGreaterThan(0), Duration.ofSeconds(10));
    }

    /**
     * Clica no link para a Política de Privacidade a partir dos Termos e Condições.
     */
    public void openPrivacyPolicyFromTerms() {
        privacyPolicyLink.shouldBe(Condition.clickable, Duration.ofSeconds(10)).click();
    }

    /**
     * Verifica se o URL atual contém o segmento legal esperado.
     *
     * @param pathSegment segmento de URL esperado (ex.: {@code /blog/terms-conditions} ou {@code /blog/privacy-policy})
     * @return {@code true} se o URL atual pertencer a {@code papergames.io} e contiver o segmento indicado
     */
    public boolean isOnLegalPath(String pathSegment) {
        String currentUrl = url();
        return currentUrl != null && currentUrl.contains("papergames.io") && currentUrl.contains(pathSegment);
    }
}
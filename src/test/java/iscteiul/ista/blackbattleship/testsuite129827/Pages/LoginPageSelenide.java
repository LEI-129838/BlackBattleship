package iscteiul.ista.blackbattleship.testsuite129827.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

import java.time.Duration;

/**
 * Page Object responsável pela autenticação no Papergames,
 * utilizando o framework Selenide.
 */
public class LoginPageSelenide {

    private static final String BASE_URL =
            "https://papergames.io/en/";

    private final SelenideElement loginButton =
            $x("//*[self::button or @role='button'][normalize-space()='Login']");

    private final SelenideElement emailInput =
            $("#mat-input-serverApp0");

    private final SelenideElement passwordInput =
            $("#mat-input-serverApp1");

    private final SelenideElement submitButton =
            $x("(//*[self::button or @role='button']" +
                    "[normalize-space()='Login'])[last()]");

    private final SelenideElement consentButton =
            $x("//button[.//span[normalize-space()='AGREE']]");

    private final SelenideElement consentOverlay =
            $(".fc-dialog-overlay");

    /**
     * Abre a página inicial e trata o consentimento de privacidade.
     */
    public void abrirPaginaInicial() {
        open(BASE_URL);
        aceitarCookiesSeNecessario();
    }

    /**
     * Aceita o consentimento caso a janela de privacidade apareça.
     */
    public void aceitarCookiesSeNecessario() {
        if (consentButton.exists()) {
            consentButton.shouldBe(visible, enabled).click();

            consentOverlay.should(disappear,
                    Duration.ofSeconds(10));
        }
    }

    /**
     * Abre a janela de autenticação.
     */
    public void abrirFormularioLogin() {
        aceitarCookiesSeNecessario();

        loginButton.shouldBe(visible, enabled).click();
        emailInput.shouldBe(visible);
    }

    /**
     * Preenche as credenciais e inicia a sessão.
     *
     * @param email email da conta
     * @param password palavra-passe da conta
     */
    public void iniciarSessao(String email, String password) {
        emailInput.shouldBe(visible).setValue(email);
        passwordInput.shouldBe(visible).setValue(password);

        submitButton.shouldBe(visible, enabled).click();

        emailInput.should(disappear, Duration.ofSeconds(15));
    }
}

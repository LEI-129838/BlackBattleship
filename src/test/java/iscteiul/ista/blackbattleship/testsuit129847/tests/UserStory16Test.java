package iscteiul.ista.blackbattleship.testsuit129847.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuit129847.pages.UserStory16Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 com Selenide para validar a US16 (Termos e Condições e Política de Privacidade).
 */
public class UserStory16Test {

    /**
     * Configura o tamanho da janela do Selenide e regista o listener do Allure Report.
     */
    @BeforeAll
    public static void globalSetUp() {
        Configuration.browserSize = "1425x794";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Valida a página de Termos e Condições (/en/blog/terms-conditions).
     */
    @Test
    @Description("US16 - Consultar Termos e Condições em /en/blog/terms-conditions")
    void viewTermsAndConditions() {
        UserStory16Page page = open("https://papergames.io/en/blog/terms-conditions", UserStory16Page.class);
        page.closeCookiePopupIfPresent();

        page.verifyHeadingContains("Terms and Conditions");
        page.verifyLegalSectionsPresent();
        assertTrue(page.isOnLegalPath("/blog/terms-conditions"),
                "O URL deveria corresponder a /en/blog/terms-conditions.");
    }

    /**
     * Valida o acesso à Política de Privacidade (/en/blog/privacy-policy) a partir dos Termos e Condições.
     */
    @Test
    @Description("US16 - Consultar Política de Privacidade em /en/blog/privacy-policy")
    void viewPrivacyPolicy() {
        UserStory16Page page = open("https://papergames.io/en/blog/terms-conditions", UserStory16Page.class);
        page.closeCookiePopupIfPresent();

        page.openPrivacyPolicyFromTerms();
        page.verifyHeadingContains("Privacy");
        page.verifyLegalSectionsPresent();
        assertTrue(page.isOnLegalPath("/blog/privacy-policy"),
                "O URL deveria corresponder a /en/blog/privacy-policy.");
    }

    /**
     * Fecha o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
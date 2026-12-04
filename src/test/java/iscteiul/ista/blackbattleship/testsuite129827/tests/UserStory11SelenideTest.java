package iscteiul.ista.blackbattleship.testsuite129827.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.LoginPageSelenide;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.UserStory11Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 11,
 * utilizando o framework Selenide.
 */
public class UserStory11SelenideTest {

    private UserStory11Selenide userStory11;
    private LoginPageSelenide loginPage;

    /**
     * Configura o Selenide e inicializa os Page Objects.
     */
    @BeforeEach
    public void setUp() {
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";

        loginPage = new LoginPageSelenide();
        userStory11 = new UserStory11Selenide();
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a consulta e abertura de um torneio.
     */
    @Test
    public void testConsultarTorneio() {
        loginPage.abrirPaginaInicial();
        loginPage.abrirFormularioLogin();

        loginPage.iniciarSessao(
                System.getenv("PAPERGAMES_EMAIL"),
                System.getenv("PAPERGAMES_PASSWORD")
        );

        userStory11.abrirMeusTorneios();
        userStory11.abrirTorneio("Torneio Teste US10");

        assertTrue(
                userStory11.paginaDeTorneioAberta(),
                "A página do torneio não foi aberta corretamente."
        );
    }
}

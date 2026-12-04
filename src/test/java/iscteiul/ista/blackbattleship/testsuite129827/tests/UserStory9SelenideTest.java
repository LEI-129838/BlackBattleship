package iscteiul.ista.blackbattleship.testsuite129827.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.LoginPageSelenide;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.UserStory9Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 9,
 * utilizando o framework Selenide.
 */
public class UserStory9SelenideTest {

    private UserStory9Selenide userStory9;
    private LoginPageSelenide loginPage;

    /**
     * Configura o Selenide e inicializa os Page Objects.
     */
    @BeforeEach
    public void setUp() {
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";

        loginPage = new LoginPageSelenide();
        userStory9 = new UserStory9Selenide();
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa o envio de uma mensagem na área de conversação.
     */
    @Test
    public void testEnviarMensagem() {
        String mensagem =
                "Olá! Esta é uma mensagem de teste da US09.";

        loginPage.abrirPaginaInicial();
        loginPage.abrirFormularioLogin();

        loginPage.iniciarSessao(
                System.getenv("PAPERGAMES_EMAIL"),
                System.getenv("PAPERGAMES_PASSWORD")
        );

        userStory9.abrirMensagens();
        userStory9.escreverMensagem(mensagem);
        userStory9.enviarMensagem();

        assertTrue(
                userStory9.mensagemFoiEnviada(mensagem),
                "A mensagem não foi encontrada na conversa."
        );
    }
}

package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 9.
 *
 * Testa o acesso à área de mensagens e o envio de uma
 * mensagem a partir da plataforma Papergames.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9;
    private LoginPage loginPage;

    /**
     * Inicializa o Firefox e cria o objeto Page Object
     * antes da execução de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
        userStory9 = new UserStory9(driver);
    }

    /**
     * Fecha o navegador depois da execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o envio de uma mensagem na área de conversação.
     *
     * O teste abre a página inicial, acede ao menu Messaging,
     * escreve uma mensagem e envia-a.
     *
     * No final, verifica se a mensagem aparece na conversa.
     */
    @Test
    public void testEnviarMensagem() {

        String mensagem = "Olá! Esta é uma mensagem de teste da US09.";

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
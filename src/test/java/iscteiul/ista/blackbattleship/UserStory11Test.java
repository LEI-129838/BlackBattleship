package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 11.
 *
 * Testa a consulta da lista de torneios do utilizador
 * e a abertura da página de um torneio específico.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11;
    private LoginPage loginPage;

    /**
     * Inicializa o Firefox e cria o objeto Page Object
     * antes da execução do teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
        userStory11 = new UserStory11(driver);
    }

    /**
     * Fecha o navegador depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a consulta e abertura de um torneio.
     *
     * Abre a página inicial, acede à lista dos meus torneios,
     * seleciona o torneio pretendido e verifica se a respetiva
     * página foi aberta.
     */
    @Test
    public void testConsultarTorneio() {


        WebDriver driver = new FirefoxDriver();

        try {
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

        } catch (Exception e) {
            e.printStackTrace();

            System.out.println("Ocorreu um erro. O Firefox vai permanecer aberto.");
            new java.util.Scanner(System.in).nextLine();

            throw e;
        } finally {
            driver.quit();
        }


    }
}
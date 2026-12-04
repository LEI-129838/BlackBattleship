package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Classe de testes JUnit correspondente à User Story 10.
 *
 * Testa o processo de criação de um torneio configurado
 * para o jogo Battleship.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 userStory10;

    /**
     * Inicializa o Firefox e cria o objeto Page Object
     * antes da execução do teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        userStory10 = new UserStory10(driver);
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
     * Testa a criação de um torneio de Battleship.
     *
     * Abre a página inicial, acede à criação de torneios,
     * seleciona o jogo Battleship e submete a criação.
     */
    @Test
    public void testCriarTorneio() {

        userStory10.abrirPaginaInicial();

        userStory10.abrirCriacaoTorneio();

        userStory10.selecionarOpcaoTorneio();

        userStory10.expandirListaJogos();

        userStory10.selecionarBattleship();

        userStory10.selecionarSugestaoTorneio();

        userStory10.criarTorneio();
    }
}
package iscteiul.ista.blackbattleship.testsuite129827.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.UserStory10Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe de testes JUnit correspondente à User Story 10,
 * utilizando o framework Selenide.
 */
public class UserStory10SelenideTest {

    private UserStory10Selenide userStory10;

    /**
     * Configura o Selenide e inicializa o Page Object.
     */
    @BeforeEach
    public void setUp() {
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";

        userStory10 = new UserStory10Selenide();
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa a criação de um torneio de Battleship.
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

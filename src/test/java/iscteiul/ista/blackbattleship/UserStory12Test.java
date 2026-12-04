package iscteiul.ista.blackbattleship;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 12.
 *
 * Testa o acesso à classificação diária completa do jogo Battleship.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Inicializa o Firefox e cria o objeto Page Object
     * antes da execução do teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        userStory12 = new UserStory12(driver);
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
     * Testa o acesso à classificação diária completa.
     *
     * Abre a página inicial, seleciona Battleship,
     * acede à opção See all e verifica se a página
     * da classificação completa foi aberta.
     */
    @Test
    public void testConsultarClassificacaoCompleta() {

        userStory12.abrirPaginaInicial();

        userStory12.selecionarBattleship();

        userStory12.abrirClassificacaoCompleta();

        assertTrue(
                userStory12.classificacaoAberta(),
                "A página da classificação completa não foi aberta."
        );
    }
}

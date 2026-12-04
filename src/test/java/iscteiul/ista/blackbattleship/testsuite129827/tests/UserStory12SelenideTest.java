package iscteiul.ista.blackbattleship.testsuite129827.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129827.Pages.UserStory12Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit correspondente à User Story 12,
 * utilizando o framework Selenide.
 */
public class UserStory12SelenideTest {

    private UserStory12Selenide userStory12;

    /**
     * Configura o Selenide e inicializa o Page Object.
     */
    @BeforeEach
    public void setUp() {
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";

        userStory12 = new UserStory12Selenide();
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Testa o acesso à classificação diária completa.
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

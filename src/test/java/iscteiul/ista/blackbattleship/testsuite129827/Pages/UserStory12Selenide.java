package iscteiul.ista.blackbattleship.testsuite129827.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class responsável pelas operações da User Story 12.
 * Permite consultar a classificação diária completa de Battleship.
 */
public class UserStory12Selenide {

    private static final String BASE_URL =
            "https://papergames.io/en/";

    private final SelenideElement battleshipImage =
            $("img[alt='Battleship']");

    private final SelenideElement seeAllLink =
            $("a[href*='/en/t/G5UTcZDoq']");

    /**
     * Abre a página inicial do Papergames.
     */
    public void abrirPaginaInicial() {
        new LoginPageSelenide().abrirPaginaInicial();
    }

    /**
     * Seleciona o jogo Battleship.
     */
    public void selecionarBattleship() {
        battleshipImage.shouldBe(visible, enabled).click();
    }

    /**
     * Abre a classificação diária completa.
     */
    public void abrirClassificacaoCompleta() {
        seeAllLink.shouldBe(visible).scrollTo();
        seeAllLink.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se a página da classificação completa foi aberta.
     *
     * @return true se o endereço corresponder à página da classificação
     */
    public boolean classificacaoAberta() {
        return url().contains("/en/t/G5UTcZDoq");
    }
}

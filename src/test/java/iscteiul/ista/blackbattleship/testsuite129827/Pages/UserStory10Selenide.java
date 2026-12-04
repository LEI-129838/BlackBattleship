package iscteiul.ista.blackbattleship.testsuite129827.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object Class responsável pelas operações da User Story 10.
 * Permite criar um torneio de Battleship.
 */
public class UserStory10Selenide {

    private static final String BASE_URL =
            "https://papergames.io/en/";

    private final SelenideElement createTournamentMenu =
            $x("//span[contains(.,'Create tournament')]");

    private final SelenideElement tournamentOption =
            $(".choice__label:nth-child(3)");

    private final SelenideElement moreGamesButton =
            $(".tf__more-games");

    private final SelenideElement battleshipOption =
            $(".mat-mdc-tooltip-trigger:nth-child(1) > " +
                    ".choice__label:nth-child(3)");

    private final SelenideElement tournamentSuggestion =
            $x("//button[contains(.,'Battleship Friday Cup')]");

    private final SelenideElement createAndShareButton =
            $x("//button[contains(.,'Create and share')]");

    /**
     * Abre a página inicial do Papergames.
     */
    public void abrirPaginaInicial() {
        new LoginPageSelenide().abrirPaginaInicial();
    }

    /**
     * Acede ao formulário de criação de torneios.
     */
    public void abrirCriacaoTorneio() {
        createTournamentMenu.shouldBe(visible, enabled).click();
    }

    /**
     * Seleciona a opção inicial de configuração do torneio.
     */
    public void selecionarOpcaoTorneio() {
        tournamentOption.shouldBe(visible, enabled).click();
    }

    /**
     * Expande a lista de jogos disponíveis.
     */
    public void expandirListaJogos() {
        moreGamesButton.shouldBe(visible, enabled).click();
    }

    /**
     * Seleciona o jogo Battleship.
     */
    public void selecionarBattleship() {
        battleshipOption.shouldBe(visible, enabled).click();
    }

    /**
     * Seleciona a sugestão Battleship Friday Cup.
     */
    public void selecionarSugestaoTorneio() {
        tournamentSuggestion.shouldBe(visible, enabled).click();
    }

    /**
     * Submete o formulário e cria o torneio.
     */
    public void criarTorneio() {
        createAndShareButton.shouldBe(visible, enabled).click();
    }
}


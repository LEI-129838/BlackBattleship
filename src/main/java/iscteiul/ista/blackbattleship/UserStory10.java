package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável pelas operações da User Story 10.
 *
 * Permite aceder ao formulário de criação de torneios,
 * selecionar Battleship e criar um novo torneio.
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL =
            "https://papergames.io/en/";

    /**
     * Localizador do menu Create tournament.
     */
    private final By createTournamentMenu =
            By.xpath("//span[contains(.,'Create tournament')]");

    /**
     * Localizador da opção inicial do formulário.
     */
    private final By tournamentOption =
            By.cssSelector(".choice__label:nth-child(3)");

    /**
     * Localizador do botão More games.
     */
    private final By moreGamesButton =
            By.cssSelector(".tf__more-games");

    /**
     * Localizador da opção Battleship.
     */
    private final By battleshipOption =
            By.cssSelector(
                    ".mat-mdc-tooltip-trigger:nth-child(1) > .choice__label:nth-child(3)"
            );

    /**
     * Localizador da sugestão de torneio Battleship Friday Cup.
     */
    private final By tournamentSuggestion =
            By.xpath("//button[contains(.,'Battleship Friday Cup')]");

    /**
     * Localizador do botão Create and share.
     */
    private final By createAndShareButton =
            By.xpath("//button[contains(.,'Create and share')]");

    /**
     * Constrói um objeto UserStory10.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial do Papergames.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
    }

    /**
     * Acede ao formulário de criação de torneios.
     */
    public void abrirCriacaoTorneio() {
        wait.until(
                ExpectedConditions.elementToBeClickable(createTournamentMenu)
        ).click();
    }

    /**
     * Seleciona a opção inicial de configuração do torneio.
     */
    public void selecionarOpcaoTorneio() {
        wait.until(
                ExpectedConditions.elementToBeClickable(tournamentOption)
        ).click();
    }

    /**
     * Expande a lista de jogos disponíveis.
     */
    public void expandirListaJogos() {
        wait.until(
                ExpectedConditions.elementToBeClickable(moreGamesButton)
        ).click();
    }

    /**
     * Seleciona o jogo Battleship para o torneio.
     */
    public void selecionarBattleship() {
        wait.until(
                ExpectedConditions.elementToBeClickable(battleshipOption)
        ).click();
    }

    /**
     * Seleciona a sugestão Battleship Friday Cup.
     */
    public void selecionarSugestaoTorneio() {
        wait.until(
                ExpectedConditions.elementToBeClickable(tournamentSuggestion)
        ).click();
    }

    /**
     * Submete o formulário e cria o torneio.
     */
    public void criarTorneio() {
        wait.until(
                ExpectedConditions.elementToBeClickable(createAndShareButton)
        ).click();
    }
}
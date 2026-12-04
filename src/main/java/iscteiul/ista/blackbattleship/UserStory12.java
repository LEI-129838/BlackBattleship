package iscteiul.ista.blackbattleship;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável pelas operações da User Story 12.
 *
 * Permite aceder ao jogo Battleship e consultar a classificação
 * diária completa dos jogadores.
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL =
            "https://papergames.io/en/";

    /**
     * Localizador da imagem do jogo Battleship.
     */
    private final By battleshipImage =
            By.xpath("//img[@alt='Battleship']");

    /**
     * Localizador da ligação para consultar a classificação completa.
     */
    private final By seeAllLink =
            By.cssSelector("a[href*='/en/t/G5UTcZDoq']");

    /**
     * Constrói um objeto UserStory12.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory12(WebDriver driver) {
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
     * Seleciona o jogo Battleship na página inicial.
     */
    public void selecionarBattleship() {
        wait.until(
                ExpectedConditions.elementToBeClickable(battleshipImage)
        ).click();
    }

    /**
     * Passa o rato por cima da opção See all e seleciona-a
     * para consultar a classificação diária completa.
     */
    public void abrirClassificacaoCompleta() {

        WebElement link = wait.until(
                ExpectedConditions.visibilityOfElementLocated(seeAllLink)
        );

        Actions actions = new Actions(driver);
        actions.moveToElement(link).perform();

        wait.until(
                ExpectedConditions.elementToBeClickable(seeAllLink)
        ).click();
    }

    /**
     * Verifica se a página da classificação completa foi aberta.
     *
     * @return true se o endereço corresponder à página da classificação
     */
    public boolean classificacaoAberta() {
        return wait.until(
                ExpectedConditions.urlContains("/en/t/G5UTcZDoq")
        );
    }
}

package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável pelas operações da User Story 11.
 *
 * Permite consultar a lista de torneios do utilizador
 * e abrir a página de um torneio específico.
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL =
            "https://papergames.io/en/";


    private final By cookieOverlay =
            By.cssSelector(".fc-dialog-overlay");


    /**
     * Localizador do menu My tournaments.
     */
    private final By myTournamentsMenu =
            By.xpath("//span[contains(.,'My tournaments')]");

    /**
     * Constrói um objeto UserStory11.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial do Papergames.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
    }


    private void esperarFechoCookies() {
        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(cookieOverlay)
            );
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("O popup de cookies continua visível.");
        }
    }


    /**
     * Acede à lista dos torneios do utilizador.
     */
    public void abrirMeusTorneios() {
        wait.until(
                ExpectedConditions.elementToBeClickable(myTournamentsMenu)
        ).click();
    }

    /**
     * Abre um torneio através do respetivo nome.
     *
     * @param nomeTorneio nome do torneio que se pretende consultar
     */
    public void abrirTorneio(String nomeTorneio) {

        By torneio = By.xpath(
                "//a[contains(normalize-space(.),'" + nomeTorneio + "')]"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(torneio)
        ).click();
    }

    /**
     * Verifica se foi aberta uma página de torneio.
     *
     * @return true se o endereço atual corresponder a uma página de torneio
     */
    public boolean paginaDeTorneioAberta() {
        return wait.until(
                ExpectedConditions.urlContains("/en/t/")
        );
    }
}
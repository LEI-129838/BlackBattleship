package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object responsável pela autenticação no Papergames.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL =
            "https://papergames.io/en/";

    private final By loginButton = By.xpath(
            "//*[self::button or @role='button']" +
                    "[normalize-space()='Login']"
    );

    private final By emailInput =
            By.id("mat-input-serverApp0");

    private final By passwordInput =
            By.id("mat-input-serverApp1");

    private final By submitButton = By.xpath(
            "(//*[self::button or @role='button']" +
                    "[normalize-space()='Login'])[last()]"
    );

    private final By consentButton = By.xpath(
            "//button[.//span[normalize-space()='AGREE']]"
    );

    /**
     * Constrói um objeto LoginPage.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );
    }

    /**
     * Abre a página inicial do Papergames.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
        aceitarCookiesSeNecessario();

    }

    /**
     * Abre a janela de autenticação.
     */
    public void abrirFormularioLogin() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        );
    }

    /**
     * Preenche as credenciais e inicia a sessão.
     *
     * @param email email da conta
     * @param password palavra-passe da conta
     */
    public void iniciarSessao(String email, String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        ).sendKeys(email);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        ).sendKeys(password);

        wait.until(
                ExpectedConditions.elementToBeClickable(submitButton)
        ).click();

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(emailInput)
            );
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("O login não foi concluído.");
            System.out.println("URL atual: " + driver.getCurrentUrl());
            System.out.println(driver.findElement(By.tagName("body")).getText());

            // Mantém o Firefox aberto para inspeção.
            new java.util.Scanner(System.in).nextLine();

            throw e;
        }
    }

    public void aceitarCookiesSeNecessario() {

        try {
            WebElement consent = new WebDriverWait(
                    driver, Duration.ofSeconds(5)
            ).until(
                    ExpectedConditions.elementToBeClickable(consentButton)
            );

            consent.click();

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(consentButton)
            );

            System.out.println("Consentimento de privacidade aceite.");

        } catch (org.openqa.selenium.TimeoutException e) {
            // O popup não apareceu.
        }
    }
}

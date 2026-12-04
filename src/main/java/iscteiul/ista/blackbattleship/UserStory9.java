package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável pelas operações da User Story 9.
 *
 * Permite aceder à área de mensagens, escrever mensagens
 * e enviá-las através da interface do Papergames.
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;


    /**
     * Localizador do menu Messaging.
     */
    private final By messagingMenu =
            By.xpath("//span[contains(.,'Messaging')]");

    /**
     * Localizador da caixa de texto das mensagens.
     */
    private final By messageInput =
            By.id("mat-input-serverApp0");

    /**
     * Localizador do botão de envio da mensagem.
     */
    private final By sendButton =
            By.cssSelector(".bg-secondary > .mat-mdc-button-touch-target");

    /**
     * Endereço da página inicial do Papergames.
     */
    private static final String BASE_URL =
            "https://papergames.io/en/";

    /**
     * Constrói um objeto UserStory9.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory9(WebDriver driver) {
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
     * Acede à área de mensagens através do menu Messaging.
     */
    public void abrirMensagens() {
        wait.until(ExpectedConditions.elementToBeClickable(messagingMenu))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
    }

    /**
     * Preenche a caixa de texto com a mensagem pretendida.
     *
     * Utiliza JavaScript para alterar o valor da caixa de texto
     * e emitir os eventos input e change, evitando o problema
     * de compatibilidade de eventos de teclado observado no Firefox.
     *
     * @param mensagem texto que será introduzido na conversa
     */
    public void escreverMensagem(String mensagem) {

        WebElement campo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(messageInput)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "var el = arguments[0];" +
                        "var p = el;" +
                        "var setter = null;" +
                        "while (p && !setter) {" +
                        "  var descriptor = Object.getOwnPropertyDescriptor(p, 'value');" +
                        "  if (descriptor && descriptor.set) setter = descriptor.set;" +
                        "  p = Object.getPrototypeOf(p);" +
                        "}" +
                        "if (!setter) throw new Error('Setter não encontrado');" +
                        "setter.call(el, arguments[1]);" +
                        "el.dispatchEvent(new Event('input', {bubbles:true}));" +
                        "el.dispatchEvent(new Event('change', {bubbles:true}));",
                campo,
                mensagem
        );
    }

    /**
     * Envia a mensagem escrita na caixa de texto.
     */
    public void enviarMensagem() {
        wait.until(ExpectedConditions.elementToBeClickable(sendButton))
                .click();
    }

    /**
     * Verifica se uma mensagem específica aparece na conversa.
     *
     * @param mensagem texto que se pretende encontrar
     * @return true se a mensagem estiver visível, false caso contrário
     */
    public boolean mensagemFoiEnviada(String mensagem) {

        By mensagemEnviada = By.xpath(
                "//*[normalize-space(text())='" + mensagem + "']"
        );

        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(mensagemEnviada)
            );
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
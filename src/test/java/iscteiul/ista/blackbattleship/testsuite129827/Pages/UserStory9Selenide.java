package iscteiul.ista.blackbattleship.testsuite129827.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object Class responsável pelas operações da User Story 9.
 * Permite aceder à área de mensagens e enviar mensagens.
 */
public class UserStory9Selenide {

    private final SelenideElement messagingMenu =
            $x("//span[contains(.,'Messaging')]");

    private final SelenideElement messageInput =
            $("#mat-input-serverApp0");

    private final SelenideElement sendButton =
            $(".bg-secondary > .mat-mdc-button-touch-target");

    /**
     * Acede à área de mensagens.
     */
    public void abrirMensagens() {
        messagingMenu.shouldBe(visible, enabled).click();
        messageInput.shouldBe(visible);
    }

    /**
     * Escreve uma mensagem na caixa de texto.
     *
     * @param mensagem texto a enviar
     */
    public void escreverMensagem(String mensagem) {
        messageInput.shouldBe(visible).setValue(mensagem);
    }

    /**
     * Envia a mensagem escrita.
     */
    public void enviarMensagem() {
        sendButton.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se a mensagem aparece na conversa.
     *
     * @param mensagem mensagem a procurar
     * @return true se a mensagem estiver visível
     */
    public boolean mensagemFoiEnviada(String mensagem) {
        try {
            $x("//*[normalize-space(text())='" + mensagem + "']")
                    .shouldBe(visible);
            return true;
        } catch (AssertionError e) {
            return false;
        }
    }
}

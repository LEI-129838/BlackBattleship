package iscteiul.ista.blackbattleship.testsuite129827.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object Class responsável pelas operações da User Story 11.
 * Permite consultar os torneios do utilizador e abrir um torneio.
 */
public class UserStory11Selenide {

    private final SelenideElement myTournamentsMenu =
            $x("//span[contains(.,'My tournaments')]");

    /**
     * Acede à lista dos torneios do utilizador.
     */
    public void abrirMeusTorneios() {
        myTournamentsMenu.shouldBe(visible, enabled).click();
    }

    /**
     * Abre um torneio através do respetivo nome.
     *
     * @param nomeTorneio nome do torneio a consultar
     */
    public void abrirTorneio(String nomeTorneio) {
        $x("//a[contains(normalize-space(.),'" + nomeTorneio + "')]")
                .shouldBe(visible, enabled).click();
    }

    /**
     * Verifica se foi aberta uma página de torneio.
     *
     * @return true se o endereço corresponder a uma página de torneio
     */
    public boolean paginaDeTorneioAberta() {
        return url().contains("/en/t/");

    }
}

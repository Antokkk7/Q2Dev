package io.cucumber.skeleton;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class StepDefinitions {

    private OmbreBlanche ombreBlanche;

    @Given("une boutique en ligne")
    public void uneBoutiqueEnLigne() {
        ombreBlanche = new OmbreBlanche();
    }


    @When("j'ajoute un livre au panier")
    public void jAjouteUnLivreAuPanier() {
        Livre livre = new Livre();
        ombreBlanche.addToBasket(livre);
    }

    @When("j'ajoute le tome {int} au panier")
    public void jAjouteUnTomeAuPanier(int tome) {
        Livre livre = new Livre(tome);
        ombreBlanche.addToBasket(livre);
    }

    @Then("le prix total est de {double}€")
    public void lePrixEstDe(double prix) {
        assertThat(ombreBlanche.basketPrice()).isEqualTo(prix);
    }

}

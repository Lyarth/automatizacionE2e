package com.co.screenplay.project.stepdefinitions;

import com.co.screenplay.project.questions.VerifyProducts;
import com.co.screenplay.project.questions.VerifyPurchase;
import com.co.screenplay.project.tasks.FillForm;
import com.co.screenplay.project.tasks.GoToEcommerce;
import com.co.screenplay.project.tasks.SelectItems;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.datatable.DataTable;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.bouncycastle.asn1.cmp.PKIStatus.waiting;

public class BuyProductsStepDefinition {
        @Before
        public void setTheStage(){
            OnStage.setTheStage(new OnlineCast());
        }
    @Given("The user go to e-commerce page")
    public void goToEcommerce() throws InterruptedException {
            theActorCalled("User").attemptsTo(GoToEcommerce.Page());

    }
    @When("Select two products")
    public void selectTwoProducts(DataTable dataTable) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(SelectItems.ToBuy(dataTable));
    }
    @Then("The user verify selected products, fill buy form and finish buy")
    public void theUserVerifySelectedProducts(DataTable data) {
        theActorInTheSpotlight().should(seeThat(VerifyProducts.InPage(data)));
        theActorInTheSpotlight().attemptsTo(FillForm.WithData(data));
        theActorInTheSpotlight().should(seeThat(VerifyPurchase.Succesfully()));
    }


}

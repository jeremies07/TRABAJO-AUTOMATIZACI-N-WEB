package org.example.StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.Pages.CarritoPage;
import org.example.Questions.CompraExitosa;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class RealizarCompra {

    @When("selecciona el boton place order")
    public void seleccionaElBotonPlaceOrder() {
        theActorInTheSpotlight().attemptsTo(Click.on(CarritoPage.REALIZAR_PEDIDO));
    }

    @And("completa los datos de compra con {string} {string} {string} {string} {string} {string}")
    public void completaLosDatosDeCompraCon(String name, String country, String city, String credit_card, String month, String year) {
        theActorInTheSpotlight().attemptsTo(Enter.theValue(name).into(CarritoPage.INP_NAME));
        theActorInTheSpotlight().attemptsTo(Enter.theValue(country).into(CarritoPage.INP_COUNTRY));
        theActorInTheSpotlight().attemptsTo(Enter.theValue(city).into(CarritoPage.INP_CITY));
        theActorInTheSpotlight().attemptsTo(Enter.theValue(credit_card).into(CarritoPage.INP_CARD));
        theActorInTheSpotlight().attemptsTo(Enter.theValue(month).into(CarritoPage.INP_MONTH));
        theActorInTheSpotlight().attemptsTo(Enter.theValue(year).into(CarritoPage.INP_YEAR));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 1");
    }

    @And("selecciona el boton compra")
    public void seleccionaElBotonCompra() {
        theActorInTheSpotlight().attemptsTo(Click.on(CarritoPage.BTN_PURCHARSE));
    }

    @Then("se debe mostrar el mensaje de compra exitosa")
    public void seDebeMostrarElMensajeDeCompraExitosa() {
        theActorInTheSpotlight().should(seeThat("Mensaje de compra exitosa", CompraExitosa.mensaje(), equalTo("Thank you for your purchase!"))
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 2");
    }
}
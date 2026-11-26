package org.example.StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CarritoPage;
import org.example.Questions.ProductoEliminado;
import org.example.Tasks.AddProductosCarrito;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.Matchers.is;

public class EliminarProductoCarrito {

    @And("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(AddProductosCarrito.agregar(producto));
    }

    @When("elimina el producto {string} del carrito")
    public void eliminaElProductoDelCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CarritoPage.BTN_ELIMINAR_PRODUCTO(producto), isClickable()).forNoMoreThan(5).seconds(),
                Click.on(CarritoPage.BTN_ELIMINAR_PRODUCTO(producto))

        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 1");
    }

    @Then("el producto {string} no debe mostrarse en el carrito")
    public void elProductoNoDebeMostrarseEnElCarrito(String producto) {
        theActorInTheSpotlight().should(seeThat("El producto no esta en el carrito", ProductoEliminado.eliminado(producto), is(true)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 2");
    }
}

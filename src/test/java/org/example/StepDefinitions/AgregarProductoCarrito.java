package org.example.StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import org.example.Pages.HomePage;
import org.example.Pages.AddProductPage;
import org.example.Questions.ProductoEnCarrito;
import org.example.Tasks.IniciarSesion;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class AgregarProductoCarrito {

    @And("inicia sesion con usuario {string} y contrasenia {string}")
    public void iniciaSesionConUsuarioYContrasenia(String username, String password) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.conCredenciales(username,password));
    }

    @When("selecciona el producto {string}")
    public void seleccionaElProducto(String producto) {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.PRODUCTO(producto)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 1");
    }

    @And("lo agrega al carro")
    public void loAgregaAlCarro() {
        theActorInTheSpotlight().attemptsTo(Click.on(AddProductPage.BTN_AGREGAR_CARRITO));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 2");
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        theActorInTheSpotlight().attemptsTo(Click.on(AddProductPage.BTN_PAGE_CARRITO));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 3");
    }

    @Then("el producto {string} debe mostrarse en el carrito")
    public void elProductoDebeMostrarseEnElCarrito(String producto) {
        theActorInTheSpotlight().should(seeThat("producto en el carrito", ProductoEnCarrito.nombre(producto), equalTo(producto)));
    }
}
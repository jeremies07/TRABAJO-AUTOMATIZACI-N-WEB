package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.AddProductPage;
import org.example.Pages.HomePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class AddProductosCarrito implements Task {
    private final String producto;

    public AddProductosCarrito(String producto) {
        this.producto = producto;
    }

    public static AddProductosCarrito agregar(String producto) {
        return Tasks.instrumented(AddProductosCarrito.class, producto);
    }

    @Override
    public <T extends Actor>void performAs(T actor){
        actor.attemptsTo(
                WaitUntil.the(HomePage.PRODUCTO(producto), isClickable()).forNoMoreThan(5).seconds(),
                Click.on(HomePage.PRODUCTO(producto)),
                WaitUntil.the(AddProductPage.BTN_AGREGAR_CARRITO, isClickable()).forNoMoreThan(5).seconds(),
                Click.on(AddProductPage.BTN_AGREGAR_CARRITO)
        );
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        actor.attemptsTo(
                WaitUntil.the(AddProductPage.BTN_PAGE_CARRITO, isClickable()).forNoMoreThan(5).seconds(),
                Click.on(AddProductPage.BTN_PAGE_CARRITO)
        );
    }
}

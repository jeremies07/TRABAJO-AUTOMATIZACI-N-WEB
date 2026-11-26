package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.AddProductPage;
import org.example.Pages.CarritoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ProductoEnCarrito {

    public static Question<String> nombre(String nombreProducto){
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(CarritoPage.PRODUCTO_EN_CARRITO(nombreProducto), isVisible()).forNoMoreThan(5).seconds()
            );
            return Text.of(CarritoPage.PRODUCTO_EN_CARRITO(nombreProducto)).answeredBy(actor);
        };
    }
}
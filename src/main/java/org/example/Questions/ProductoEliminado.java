package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CarritoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;

public class ProductoEliminado {
    public static Question<Boolean> eliminado(String producto){
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(CarritoPage.PRODUCTO_EN_CARRITO(producto), isNotVisible()).forNoMoreThan(3).seconds()
            );
            return !Visibility.of(CarritoPage.PRODUCTO_EN_CARRITO(producto)).answeredBy(actor);
        };
    }
}
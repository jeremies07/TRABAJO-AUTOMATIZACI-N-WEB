package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CarritoPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompraExitosa {
    public static Question<String> mensaje(){
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(CarritoPage.COMPRA_EXITOSA, isVisible()).forNoMoreThan(5).seconds()
            );
            return Text.of(CarritoPage.COMPRA_EXITOSA).answeredBy(actor);
        };
    }
}
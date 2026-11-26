package org.example.Pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class AddProductPage {

    public static final Target BTN_AGREGAR_CARRITO = Target.the("Boton para agregar producto al carrito")
            .located(By.xpath("//a[text() = 'Add to cart']"));

    public static Target BTN_PAGE_CARRITO = Target.the("Boton para ir a la pagina carrito")
            .located(By.id("cartur"));

}
package org.example.Pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CarritoPage {

    public static Target PRODUCTO_EN_CARRITO(String nombreProducto){
        return Target.the("Producto "+nombreProducto)
                .located(By.xpath("//td[text() = '"+nombreProducto+"']"));
    }

    public static Target BTN_ELIMINAR_PRODUCTO(String producto){
        return Target.the("Boton delete para "+ producto)
                .located(By.xpath("//tbody[@id='tbodyid']//tr[td[text()='"+producto+"']]//a[text()='Delete']"));
    }

    public static final Target REALIZAR_PEDIDO = Target.the("Realizar pedido de compra")
            .located(By.xpath("//button[text()='Place Order']"));

    public static final Target INP_NAME = Target.the("Input para ingresar nombre")
            .located(By.id("name"));

    public static final Target INP_COUNTRY = Target.the("Input para ingresar pais")
            .located(By.id("country"));

    public static final Target INP_CITY = Target.the("Input para ingresar ciudad")
            .located(By.id("city"));

    public static final Target INP_CARD = Target.the("Input para ingresar tarjeta")
            .located(By.id("card"));

    public static final Target INP_MONTH = Target.the("Input para ingresar mes")
            .located(By.id("month"));

    public static final Target INP_YEAR = Target.the("Input para ingresar año")
            .located(By.id("year"));

    public static final Target BTN_PURCHARSE = Target.the("Boton para realizar compra")
            .located(By.xpath("//button[text()='Purchase']"));

    public static final Target COMPRA_EXITOSA = Target.the("Mensaje de compra exitosa")
            .located(By.xpath("//div[contains(@class,'sweet-alert')]//h2"));
}
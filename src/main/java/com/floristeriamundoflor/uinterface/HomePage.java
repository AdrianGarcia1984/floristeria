package com.floristeriamundoflor.uinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class HomePage extends PageObject {
    public static final Target BTN_AGRADECIMIENTOS = Target.the("Botón de agradecimientos")
            .locatedBy("//a[contains(text(),'Agradecimientos')]");
    public static final Target ITEM_PRODUCTO_1 = Target.the("Botón de agradecimientos")
            .locatedBy("//a[contains(@title, 'MDF 00015')]");

    public static final Target ITEM_PRODUCTO_2 = Target.the("Botón de agradecimientos").locatedBy("//a[contains(@title, 'MDF 00029')]");
    public static final Target BTN_CARRITO_COMPRAS = Target.the("Botón de agradecimientos").locatedBy("//button[@class='single_add_to_cart_button button alt']");
    public static final Target BTN_SEGUIR_COMPRANDO = Target.the("Botón de agradecimientos").locatedBy("//a[contains(text(),'Seguir comprando')]");
    public static final Target BTN_INICIO = Target.the("Botón de agradecimientos").locatedBy("//a[contains(text(),'Inicio')]");
    public static final Target ITEM_PRODUCTO = Target.the("Botón de agradecimientos").locatedBy("//td[@data-title='Producto']");
}

package com.floristeriamundoflor.question;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.floristeriamundoflor.uinterface.HomePage.ITEM_PRODUCTO;

public class VerificarCantidadProductos implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        List<WebElementFacade> productos = ITEM_PRODUCTO.resolveAllFor(actor);
        if (productos.size() == 2) {
            return true; // Retorna verdadero si hay exactamente dos productos
        }
        return false;
    }

    public static VerificarCantidadProductos cantidadProductos() {
        return new VerificarCantidadProductos();
    }
}

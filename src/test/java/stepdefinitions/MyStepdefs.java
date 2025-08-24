package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;

import static com.floristeriamundoflor.question.VerificarCantidadProductos.cantidadProductos;
import static com.floristeriamundoflor.uinterface.HomePage.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class MyStepdefs {
    @Dado("que el usuario ingresa a la pagina floristeriamundoflor")
    public void queElUsuarioIngresaALaPaginaFloristeriamundoflor() {
        theActorInTheSpotlight().attemptsTo(
                Open.url("https://www.floristeriamundoflor.com/")
        );
    }

    @Y("el usuario navega a la categoría Agradecimientos")
    public void elUsuarioNavegaALaCategoria() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(BTN_AGRADECIMIENTOS)
        );

    }

    @Cuando("el usuario añade dos productos de la categoría Agradecimientos al carrito de compras")
    public void elUsuarioAniadeDosProductosDeLaCategoriaAlCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(ITEM_PRODUCTO_1),
                Click.on(BTN_CARRITO_COMPRAS),
                Click.on(BTN_SEGUIR_COMPRANDO),
                Click.on(BTN_INICIO)
        );
        theActorInTheSpotlight().attemptsTo(
                Click.on(BTN_AGRADECIMIENTOS),
                Click.on(ITEM_PRODUCTO_2),
                Click.on(BTN_CARRITO_COMPRAS)
        );
    }

    @Entonces("debería ver los productos añadidos en el carrito de compras")
    public void deberiaVerLosProductosAniadidos() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(cantidadProductos()).isTrue()
        );
    }

}

package automationtest.steps;

import automationtest.pages.HomePage;
import automationtest.pages.LoginPage;
import automationtest.pages.ProductPage;
import io.cucumber.java.es.*;

public class AutomationSteps {

    HomePage home = new HomePage();
    LoginPage login = new LoginPage();
    ProductPage product = new ProductPage();

    @Dado("el usuario abre el sitio Bon-Bonite")
    public void abrir_sitio() {
        home.openAndMaximize();
        home.aceptarCookies();
        home.irAlLogin();
    }

    @Cuando("inicia sesión con sus credenciales")
    public void iniciar_sesion() {
        login.iniciarSesion("1152696923", "Agosto2022*");
    }

    @Cuando("navega a la categoria Zapatos")
    public void navegar_a_categoria() {
        home.irACategoria();
    }

    @Cuando("selecciona un producto disponible")
    public void seleccionar_producto() {
        product.seleccionarPrimerProducto();
    }

    @Cuando("lo agrega al carrito")
    public void agregar_al_carrito() {
        product.agregarAlCarrito();
    }

    @Entonces("finaliza el proceso de compra")
    public void finalizar_compra() {
        product.finalizarCompra();
    }

}

package automationtest.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import java.util.List;

public class ProductPage extends PageObject {

    private static final By FIRST_PRODUCT_LINK = By
            .cssSelector("div.bg-bb-product-gray.product-wrapper-with-variation a[href*='/producto/']");

    private static final By SIZE_BUTTONS = By
            .cssSelector("button[data-attribute_name='attribute_pa_talla']:not([disabled])");

    private static final By ADD_TO_CART = By.cssSelector("button.single_add_to_cart_button, a.buy_now_link");

    private static final By VIEW_CART = By.cssSelector("a.button.continue");

    public void seleccionarPrimerProducto() {
        waitABit(800);
        WebElementFacade first = $(FIRST_PRODUCT_LINK);
        try {
            first.click();
        } catch (Exception e) {
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", first);
        }
    }

    public void agregarAlCarrito() {

        List<WebElementFacade> tallas = findAll(SIZE_BUTTONS);
        if (!tallas.isEmpty()) {
            try {
                tallas.get(0).click();
            } catch (Exception e) {
                ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", tallas.get(0));
            }
        }

        WebElementFacade add = $(ADD_TO_CART).waitUntilClickable();
        try {
            add.click();
        } catch (Exception e) {
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", add);
        }
    }

    public void finalizarCompra() {
        $(By.cssSelector("a.checkout-button"))
                .waitUntilClickable()
                .click();
    }
}

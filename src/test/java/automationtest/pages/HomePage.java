package automationtest.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://www.bon-bonite.com/")
public class HomePage extends PageObject {

    public void irAlLogin() {
        $(By.xpath("//a[@href='https://www.bon-bonite.com/mi-cuenta/']")).click();
    }

    public void openAndMaximize() {
        open();
        getDriver().manage().window().maximize();
    }

    public void aceptarCookies() {
        try {
            if ($(By.id("cookiescript_accept")).isVisible()) {
                $(By.id("cookiescript_accept")).click();
            }
        } catch (Exception ignored) {

        }
    }

    public void irACategoria() {
        $(By.xpath("//li[@id='menu-item-10']//a[normalize-space()='Zapatos']"))
                .waitUntilClickable()
                .click();

    }

}

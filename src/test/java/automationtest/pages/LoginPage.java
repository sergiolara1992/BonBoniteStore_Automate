package automationtest.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {
      
      public void iniciarSesion(String usuario, String contrasena) {
            $(By.id("username")).sendKeys(usuario);
            $(By.id("password")).sendKeys(contrasena);
            $(By.name("login")).click();

            
            getDriver().get("https://www.bon-bonite.com/");
      }
}

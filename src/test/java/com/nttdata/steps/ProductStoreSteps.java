package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import com.nttdata.page.ProductStorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.core.DriverManager.esperaImplicita;

public class ProductStoreSteps {
    private WebDriver driver;

    //constructor
    public ProductStoreSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void iniciaSesion() {
        this.driver.findElement(ProductStorePage.loginSubmit).click();
    }

    public void creaUsuario() {
        this.driver.findElement(ProductStorePage.loginCreation).click();
    }

    public void tipoTratamiento() {
        this.driver.findElement(ProductStorePage.tratamiento).click();
    }

    public void datosUsuario(String nombre, String apellido, String correo, String clave, String fecha_naci) {
        this.driver.findElement(ProductStorePage.nombreImput).sendKeys(nombre);
        this.driver.findElement(ProductStorePage.apellidoImput).sendKeys(apellido);
        this.driver.findElement(ProductStorePage.correoImput).sendKeys(correo);
        this.driver.findElement(ProductStorePage.claveImput).sendKeys(clave);
        this.driver.findElement(ProductStorePage.fechaNaciImput).sendKeys(fecha_naci);
    }

    public void politicaUsuario(){
        this.driver.findElement(ProductStorePage.politicaUnoclick).click();
        this.driver.findElement(ProductStorePage.politicaDosclick).click();
        this.driver.findElement(ProductStorePage.politicaTresclick).click();
        this.driver.findElement(ProductStorePage.politicaCuatroclick).click();
    }

    public void usuarioCreado(){
        this.driver.findElement(ProductStorePage.grabaUsuario).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(500));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductStorePage.grabaUsuario));
    }
}

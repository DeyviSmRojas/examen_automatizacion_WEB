package com.nttdata.stepsdefinitions;

import com.nttdata.steps.InventorySteps;
import com.nttdata.steps.MercadoLibreSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.*;


public class MercadoLibreStep {

    private WebDriver driver;

    private InventorySteps inventorySteps(WebDriver driver){
        return new InventorySteps(driver);
    }

    @Given("estoy en la pagina de MercadoLibre")
    public void estoyEnLaPaginaDeMercadoLibre() {
        driver = getDriver();
        driver.get("https://www.mercadolibre.com.ar/");
        screenShot();
    }

    @When("busco un producto {string}")
    public void buscoUnProducto(String producto) {
        MercadoLibreSteps buscar = new MercadoLibreSteps(driver);
        buscar.buscarProducto(producto);
        screenShot();
    }

    @Then("una lista de resultados")
    public void unaListaDeResultados() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("valido el primer titulo del resultado sea {string}")
    public void validoElPrimerTituloDelResultadoSea(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}

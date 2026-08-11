package com.nttdata.stepsdefinitions;

import com.nttdata.steps.InventorySteps;
import com.nttdata.steps.ProductStoreSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.*;

public class ProductStoreStepsDef {

    private WebDriver driver;


    @Given("estoy en la pagina de la tienda {string}")
    public void estoyEnLaPaginaDeLaTienda(String arg0) {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");
        screenShot();
    }

    @When("doy click en la opcion iniciar sesion")
    public void doyClickEnLaOpcionIniciarSesion() {
        ProductStoreSteps clicklogin = new ProductStoreSteps(driver);
        clicklogin.iniciaSesion();
    }

    @And("doy click en el link text cree una cuenta aqui")
    public void doyClickEnElLinkTextCreeUnaCuentaAqui() {
        ProductStoreSteps creaLogin = new ProductStoreSteps(driver);
        creaLogin.creaUsuario();
    }

    @And("lleno los campos del formulario para el registro {string} {string} {string} {string} {string}")
    public void llenoLosCamposDelFormularioParaElRegistro(String nombre, String apellido, String correo, String clave, String fecha_naci) {
        ProductStoreSteps clickTratamiento = new ProductStoreSteps(driver);
        clickTratamiento.tipoTratamiento();

        ProductStoreSteps datosUsuario = new ProductStoreSteps(driver);
        datosUsuario.datosUsuario(nombre, apellido, correo, clave, fecha_naci);

        ProductStoreSteps clickPoliticas = new ProductStoreSteps(driver);
        clickPoliticas.politicaUsuario();
        screenShot();
    }

    @Then("doy click en el boton guardar y se visualiza logueo exitoso")
    public void doyClickEnElBotonGuardarYSeVisualizaLogueoExitoso() {
        ProductStoreSteps creandoUsuario = new ProductStoreSteps(driver);
        creandoUsuario.usuarioCreado();
        screenShot();
    }
}

package com.nttdata.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MercadoLibreSteps {
    private WebDriver driver;

    public MercadoLibreSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void buscarProducto(String producto) {
        WebElement searchBox = driver.findElement(By.name("as_word"));
        searchBox.sendKeys(producto);
        searchBox.submit();
    }
}

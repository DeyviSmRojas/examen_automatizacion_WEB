package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductStorePage {

    public static By loginSubmit = By.id("_desktop_user_info");
    public static By loginCreation = By.className("no-account");
    public static By tratamiento = By.className("radio-inline");
    public static By nombreImput = By.id("field-firstname");
    public static By apellidoImput = By.id("field-lastname");
    public static By correoImput = By.id("field-email");
    public static By claveImput = By.id("field-password");
    public static By fechaNaciImput = By.id("field-birthday");
    public static By politicaUnoclick = By.name("optin");
    public static By politicaDosclick = By.name("psgdpr");
    public static By politicaTresclick = By.name("newsletter");
    public static By politicaCuatroclick = By.name("customer_privacy");
    public static By grabaUsuario = By.xpath("//*[@id=\"customer-form\"]/footer/button");
}

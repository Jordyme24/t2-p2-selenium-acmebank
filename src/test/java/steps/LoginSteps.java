package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class LoginSteps {
    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        driver.get(Objects.requireNonNull(
                getClass().getResource("/login_acmebank.html")).toString());
    }

    @When("Se escribe el username {string}")
    public void escribirUsername(String username) {
        driver.findElement(By.id("username")).sendKeys(username);
    }

    @When("Se escribe el password {string}")
    public void escribirPassword(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("Se hace clic en el boton de login")
    public void clicLogin() {
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals(mensajeEsperado, mensaje);
    }
}
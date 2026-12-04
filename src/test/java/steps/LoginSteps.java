package steps;

import io.cucumber.java.en.Given;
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
}
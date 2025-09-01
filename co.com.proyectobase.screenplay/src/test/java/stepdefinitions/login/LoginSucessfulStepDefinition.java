package stepdefinitions.login;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class LoginSucessfulStepDefinition {

    @Managed(driver = "chrome")
    WebDriver browser;

    Actor alan = Actor.named("Alan");

    @Given("the user open application web Viliv")
    public void theUserOpenApplicationWebViliv() {
        alan.can(BrowseTheWeb.with(browser));
        alan.attemptsTo(Open.browserOn().the(new VilivHomePage()));
    }

    @When("enter your credentials")
    public void enterYourCredentials() {
        // Aquí luego implementas la Task para ingresar usuario/contraseña
    }

    @Then("the user valid your name in home page")
    public void theUserValidYourNameInHomePage() {
        // Aquí implementas una Question para validar que aparece el nombre
    }

    @Then("the user observes {string}")
    public void theUserObservesMessage(String message) {
        // Aquí implementas una Question para verificar el mensaje
    }
}

package runner;

import io.cucumber.java.en.*;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;
@Test
@CucumberOptions(
        features = "src/test/resources",
        glue = "runner",
        plugin = {"pretty"}
)

public class TestSteps {
    @Given("Uzytkownik znajduje się na stronie glownej sklepu")
    public void uzytkownik_znajduje_się_na_stronie_glownej_sklepu() {
        System.out.println("Uzytkownik znajduje się na stronie glownej sklepu");
    }

    @When("Przejscie do strony My Account")
    public void przejscieDoStronyMyAccount() {
        System.out.println("Przejscie do strony My Account");

    }

    @And("Wprowadzamy poprawne dane do formularza rejestracji")
    public void wprowadzamyPoprawneDaneDoFormularzaRejestracji() {
        System.out.println("Wprowadzamy poprawne dane do formularza rejestracji");

    }

    @Then("Uzytkownik zostaje przekierowany do strony My Account")
    public void uzytkownikZostajePrzekierowanyDoStronyMyAccount() {
        System.out.println("Uzytkownik zostaje przekierowany do strony My Account");

    }

    @But("Nie jest widoczny formularz rejestracji uzytkownika")
    public void nieJestWidocznyFormularzRejestracjiUzytkownika() {
        System.out.println("Nie jest widoczny formularz rejestracji uzytkownika");
    }
}

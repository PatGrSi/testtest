package runner;

import com.github.javafaker.Faker;
import io.cucumber.java.en.*;
import io.cucumber.testng.CucumberOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pl.testelka.fakestore.utils.DriverFactory;

import java.time.Duration;
import java.util.Locale;

import static java.lang.Thread.sleep;

@Test
@CucumberOptions(
        features = "src/test/resources",
        glue = "runner",
        plugin = {"pretty"}
)

public class TestSteps {
    @Given("Uzytkownik znajduje sie na stronie glownej sklepu")
    public void uzytkownik_znajduje_sie_na_stronie_glownej_sklepu() {
        System.out.println("1");
        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().get("https://fakestore.testelka.pl/");
        System.out.println("2");
    }

    @When("Przejscie do strony My Account")
    public void przejscieDoStronyMyAccount() {


        System.out.println("Moje konto");
        DriverFactory.getDriver().findElement(By.id("menu-item-201")).click();
        System.out.println("3");

    }

    @And("Wprowadzamy poprawne dane do formularza rejestracji")
    public void wprowadzamyPoprawneDaneDoFormularzaRejestracji() {
        Faker faker = new Faker();
        DriverFactory.getDriver().findElement(By.id("reg_email")).sendKeys(faker.internet().emailAddress());
        DriverFactory.getDriver().findElement(By.id("reg_password")).sendKeys(faker.internet().password());
        DriverFactory.getDriver().findElement(By.name("register")).click();

    }

    @Then("Uzytkownik zostaje przekierowany do strony My Account")
    public void uzytkownikZostajePrzekierowanyDoStronyMyAccount() {
         int wylogujLinksSize = DriverFactory.getDriver().findElements(By.linkText("Wyloguj")).size();
        Assert.assertTrue(wylogujLinksSize > 0, "Uzytkownik nie zostal przekierowany do strony My Account");
    }

    @But("Nie jest widoczny formularz rejestracji uzytkownika")
    public void nieJestWidocznyFormularzRejestracjiUzytkownika() {
        System.out.println("Nie jest widoczny formularz rejestracji uzytkownika");
    }
}

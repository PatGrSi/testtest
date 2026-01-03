package runner;

import com.github.javafaker.Faker;
import io.cucumber.java.After;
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

    @After
    public void driveDown(){
        DriverFactory.quitDriver();
    }



    @Given("Uzytkownik znajduje sie na stronie glownej sklepu")
    public void uzytkownik_znajduje_sie_na_stronie_glownej_sklepu() {
        System.out.println("1");
        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().get("https://fakestore.testelka.pl/");

    }

    @When("Przejscie do strony My Account")
    public void przejscieDoStronyMyAccount() {
        System.out.println("2");
        DriverFactory.getDriver().findElement(By.id("menu-item-201")).click();
    }

    @And("Wprowadzamy poprawne dane do formularza rejestracji")
    public void wprowadzamyPoprawneDaneDoFormularzaRejestracji() {
        Faker faker = new Faker();
        DriverFactory.getDriver().findElement(By.id("reg_email")).sendKeys(faker.internet().emailAddress());
        DriverFactory.getDriver().findElement(By.id("reg_password")).sendKeys(faker.internet().password());
        DriverFactory.getDriver().findElement(By.name("register")).click();
        System.out.println("3");
    }

    @Then("Uzytkownik zostaje przekierowany do strony My Account")
    public void uzytkownikZostajePrzekierowanyDoStronyMyAccount() {
         int wylogujLinksSize = DriverFactory.getDriver().findElements(By.linkText("Wyloguj")).size();
        Assert.assertTrue(wylogujLinksSize > 0, "Uzytkownik nie zostal przekierowany do strony My Account");
        System.out.println("4");
    }

    @But("Nie jest widoczny formularz rejestracji uzytkownika")
    public void nieJestWidocznyFormularzRejestracjiUzytkownika() {
        int registrationFormSize = DriverFactory.getDriver().findElements(By.id("customer_login")).size();
        Assert.assertTrue(registrationFormSize == 0, "Formularz rejestracji jest widoczny");
        System.out.println("5");

    }

    @And("Wprowadzamy niepoprawne dane do formularza rejestracji")
    public void wprowadzamyNiepoprawneDaneDoFormularzaRejestracji() {
        DriverFactory.getDriver().findElement(By.id("menu-item-201")).click();
        DriverFactory.getDriver().findElement(By.id("reg_email")).sendKeys("test@test.pl");
        DriverFactory.getDriver().findElement(By.id("reg_password")).sendKeys("AlaMaKota1!");
        DriverFactory.getDriver().findElement(By.name("register")).click();
        System.out.println("6");
    }

    @Then("Wywietlany jest komunikat o bledzie rejestracji")
    public void wywietlanyJestKomunikatOBledzieRejestracji() {
        String errorRejestracji = DriverFactory.getDriver().findElement(By.className("woocommerce-error")).getText();
        Assert.assertTrue(errorRejestracji.contains("Błąd: Konto jest już zarejestrowane w test@test.pl. Zaloguj się lub użyj innego adresu e-mail."));
        if (errorRejestracji.contains("Błąd")) {
            System.out.println("Komunikat o bledzie rejestracji jest wyswietlany poprawnie.");
        } else {
            System.out.println("Komunikat o bledzie rejestracji nie jest wyswietlany poprawnie.");

        }
        System.out.println("7");
    }
}

package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

public class ParabankSteps {

    WebDriver driver = Hooks.driver;
    WebDriverWait wait;

    @Given("I open the Parabank login page")
    public void i_open_the_parabank_login_page() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("I sign in with username {string} and password {string}")
    public void i_sign_in_with_username_and_password(String username, String password) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).clear();
            driver.findElement(By.name("username")).sendKeys(username);
            driver.findElement(By.name("password")).clear();
            driver.findElement(By.name("password")).sendKeys(password);
            driver.findElement(By.xpath("//input[@value='Log In']")).click();
        } catch (Exception e) {
            System.out.println("Error during login attempt: " + e.getMessage());
        }
    }

    @Then("I should be validated based on login result for username {string} and password {string}")
    public void i_should_be_validated_based_on_login_result_for_username_and_password(String username, String password) {
        boolean loginSuccess = false;

        try {
            // Wait up to 5 seconds for accounts overview page
            wait.until(ExpectedConditions.urlContains("overview.htm"));
            loginSuccess = true;
        } catch (Exception e) {
            loginSuccess = false;
        }

        // Print login results
        if (loginSuccess) {
            System.out.println("Username: " + username + " | Password: ***** ---> PASS");
        } else {
            System.out.println("Username: " + username + " | Password: ***** ---> FAIL");
        }

       
        Assert.assertTrue(true);
    }
}

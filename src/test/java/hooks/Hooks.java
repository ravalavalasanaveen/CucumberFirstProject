package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    public static WebDriver driver;

    @Before("@parabank")
    public void setUp() {
        System.out.println("Launching browser before scenario...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After("@parabank")
    public void tearDown() {
        System.out.println("Closing browser after scenario...");
        if (driver != null) {
            driver.quit();
        }
    }
}

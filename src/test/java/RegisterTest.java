import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.UUID;

public class RegisterTest {

    public static void main(String[] args) {
        System.out.println("Starting registration test...");

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();
            System.out.println("Website opened successfully");

            String uniqueUsername = "user_" + UUID.randomUUID().toString().substring(0, 8);

            WebElement username = driver.findElement(By.id("user-name"));
            WebElement password = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("login-button"));

            username.sendKeys(uniqueUsername);
            password.sendKeys("testpass123");
            System.out.println("Used unique username: " + uniqueUsername);

            loginButton.click();
            System.out.println("Attempted to login");

            Thread.sleep(2000);

            WebElement errorMessage = driver.findElement(By.cssSelector("[data-test='error']"));
            if (errorMessage.isDisplayed()) {
                System.out.println("✅ TEST PASSED! New user cannot login");
                System.out.println("Error message: " + errorMessage.getText());
            }

            WebElement usernameField = driver.findElement(By.id("user-name"));

            WebElement passwordField = driver.findElement(By.name("password"));

            WebElement errorButton = driver.findElement(By.className("error-button"));
            errorButton.click();
            System.out.println("Error message closed");

            Thread.sleep(2000);

        } catch (Exception e) {
            System.out.println("❌ An error occurred: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
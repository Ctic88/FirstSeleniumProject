import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) {
        System.out.println("Starting login test...");

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();
            System.out.println("Website opened successfully");

            WebElement username = driver.findElement(By.id("user-name"));
            WebElement password = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("login-button"));

            username.sendKeys("standard_user");
            password.sendKeys("secret_sauce");
            System.out.println("Filled username and password");

            loginButton.click();
            System.out.println("Login button clicked");

            Thread.sleep(2000);

            WebElement pageTitle = driver.findElement(By.className("title"));
            if (pageTitle.isDisplayed()) {
                System.out.println("✅ TEST PASSED! Login successful!");
                System.out.println("We are on page: " + pageTitle.getText());
            } else {
                System.out.println("❌ TEST FAILED! Login failed!");
            }

            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("❌ An error occurred: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
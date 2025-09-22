import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.UUID;

public class RegisterTest {

    public static void main(String[] args) {
        System.out.println("Starting registration test for ParaBank...");


        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://parabank.parasoft.com/parabank/index.htm");
            driver.manage().window().maximize();
            System.out.println("ParaBank website opened successfully");


            WebElement registerLink = driver.findElement(By.linkText("Register"));
            registerLink.click();
            System.out.println("Clicked on Register link");

            Thread.sleep(2000);


            String uniqueUsername = "user" + UUID.randomUUID().toString().substring(0, 8);


            driver.findElement(By.id("customer.firstName")).sendKeys("Luke");
            driver.findElement(By.id("customer.lastName")).sendKeys("Skywalker");
            driver.findElement(By.id("customer.address.street")).sendKeys("strada minunata");
            driver.findElement(By.id("customer.address.city")).sendKeys("Pamant");
            driver.findElement(By.id("customer.address.state")).sendKeys("Romania");
            driver.findElement(By.id("customer.address.zipCode")).sendKeys("410000");
            driver.findElement(By.id("customer.phoneNumber")).sendKeys("123-456-789");
            driver.findElement(By.id("customer.ssn")).sendKeys("123123123");


            driver.findElement(By.id("customer.username")).sendKeys(uniqueUsername);
            driver.findElement(By.id("customer.password")).sendKeys("pass123");
            driver.findElement(By.id("repeatedPassword")).sendKeys("pass123");

            System.out.println("Registration form filled with username: " + uniqueUsername);


            WebElement registerButton = driver.findElement(By.cssSelector("input[value='Register']"));
            registerButton.click();
            System.out.println("Clicked Register button");

            Thread.sleep(3000);


            WebElement successMessage = driver.findElement(By.cssSelector(".title"));
            if (successMessage.isDisplayed() && successMessage.getText().contains("Welcome")) {
                System.out.println("TEST PASSED! Registration successful!");
                System.out.println("Welcome message: " + successMessage.getText());
            } else {
                System.out.println("Registration might have failed");
            }

            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
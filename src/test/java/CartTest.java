import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CartTest {

    public static void main(String[] args) {
        System.out.println("Starting shopping cart test...");

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
            System.out.println("Logged in successfully");

            Thread.sleep(2000);

            WebElement addToCartButton = driver.findElement(By.cssSelector(".btn_inventory"));
            String buttonTextBefore = addToCartButton.getText();
            addToCartButton.click();
            System.out.println("Clicked 'Add to Cart' button");

            Thread.sleep(1000);

            WebElement cartButton = driver.findElement(By.cssSelector(".btn_inventory"));
            String buttonTextAfter = cartButton.getText();

            if (buttonTextAfter.equals("Remove")) {
                System.out.println("✅ TEST PASSED! Product was added to cart");
                System.out.println("Button changed from '" + buttonTextBefore + "' to '" + buttonTextAfter + "'");
            } else {
                System.out.println("❌ Button text didn't change as expected");
            }

            WebElement cartLink = driver.findElement(By.className("shopping_cart_link"));
            cartLink.click();
            System.out.println("Opened shopping cart page");

            Thread.sleep(2000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("cart.html")) {
                System.out.println("✅ Successfully navigated to cart page");

                try {
                    WebElement productInCart = driver.findElement(By.className("inventory_item_name"));
                    System.out.println("✅ Product in cart: " + productInCart.getText());
                } catch (Exception e) {
                    System.out.println("❌ No products found in cart");
                }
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
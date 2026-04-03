package basics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class Gigintro {

    public static void main(String[] args) {
        
        
        ChromeOptions options = new ChromeOptions();
        
       
        options.addArguments("--incognito");
        
        
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        
        
        

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
           
            driver.get("https://www.saucedemo.com/");

           
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
            
            Thread.sleep(2000);

            
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            driver.findElement(By.className("shopping_cart_link")).click();
            
            Thread.sleep(2000);

            
            WebElement cartHeader = driver.findElement(By.className("title"));
            if (cartHeader.getText().equals("Your Cart")) {
                System.out.println("Test Status: PASSED");
            }

            
            Thread.sleep(3000); 

        } catch (Exception e) {
            System.err.println("Test Failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
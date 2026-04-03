package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocaters1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
//driver.findElement(By.xpath("/html/body/div/header/div/div/div[2]/div/form/div[2]/div/input")).sendKeys("iphone");
		
		
//driver.findElement(By.xpath("//a[@data-csa-c-content-id=\"nav_cs_mobiles\"]")).click();	
driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys("iphone");
driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click();
String price=driver.findElement(By.xpath("//span[contains(text(), 'iPhone 17 Pro 256 GB: 15.93 cm (6.3″) Display') and contains(text(), 'Deep Blue')]/ancestor::span[@class='a-declarative']//span[@class='a-price-whole']")).getText();
	System.out.println(price);	}

}

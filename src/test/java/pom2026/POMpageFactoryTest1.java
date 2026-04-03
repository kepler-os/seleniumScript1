package pom2026;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pomForLocatersAndActions.POMpageFactory1;

public class POMpageFactoryTest1 {
	public static void main(String [] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	POMpageFactory1 p=new POMpageFactory1(driver);
	p.login("standard_user", "secret_sauce");

}
	}

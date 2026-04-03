package pom2026;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pomForLocatersAndActions.POMclass01;

public class POMTestclass1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		POMclass01 pm= new POMclass01(driver);
		
		pm.lgn("standard_user", "secret_sauce");

		
	}

}

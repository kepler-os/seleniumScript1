package pomForLocatersAndActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class POMclass01 {
	
	WebDriver driver;
	
	public POMclass01(WebDriver driver){ /*if you no write public here this constructer won't be accesible outside this
	                                        package and we have test logic in src/test in different package.*/ 
		this.driver=driver;                 
	}                                          
	
	By user=By.xpath("//input[@id='user-name']");  //Elements
	By pass=By.xpath("//input[@id='password']");
	By loginbtn=By.xpath("//input[@id='login-button']");
	
	
	public void lgn(String username, String password) { //Actions
		
		
		driver.findElement(user).sendKeys(username);
		driver.findElement(pass).sendKeys(password);
		driver.findElement(loginbtn).click();
		
	}
	
	

}

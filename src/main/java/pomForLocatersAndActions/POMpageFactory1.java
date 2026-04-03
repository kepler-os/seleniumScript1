package pomForLocatersAndActions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class POMpageFactory1 {
	WebDriver driver;
	public POMpageFactory1(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy (id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginbtn;
	
	public void login(String user,String pass) {
		
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbtn.click();
		
	}

}

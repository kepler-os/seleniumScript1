package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxRadiobutton9 {

	public static void main(String[] args) throws Throwable {
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		WebElement checkbox1=driver.findElement(By.xpath("//input[@type='checkbox'][1]"));
		WebElement checkbox2=driver.findElement(By.xpath("//input[@type='checkbox'][2]"));
		System.out.println(checkbox1.isSelected());
		
		Thread.sleep(Duration.ofSeconds(5));
		checkbox1.click();
		System.out.println(checkbox1.isSelected());
		System.out.println(checkbox2.isSelected());
		Thread.sleep(Duration.ofSeconds(5));
		checkbox2.click();
		System.out.println(checkbox2.isSelected());
		
		
			
		}

	}



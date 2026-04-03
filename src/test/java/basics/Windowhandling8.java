package basics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandling8 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.manage().window().maximize();
		String parentwin=driver.getWindowHandle();
		
		
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		Set<String>wins=driver.getWindowHandles();
		
		for(String win:wins) {
		
		if(!parentwin.equals(win)) {
			
			driver.switchTo().window(win);
			System.out.println(driver.findElement(By.xpath("//h3")).getText());
		}
		
		

	}
		}

}

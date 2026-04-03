package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions4 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		/*driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		WebElement button=driver.findElement(By.xpath("//button[contains(text(),'Double-Click')]"));
		Actions act=new Actions(driver);
		act.doubleClick(button).perform();*/
		
		/* driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Drag and Drop")).click();
		WebElement drag=driver.findElement(By.xpath("//div[@id='column-a']"));
		WebElement drop=driver.findElement(By.xpath("//div[@id='column-b']"));
		Actions act=new Actions(driver);
		act.dragAndDrop(drag, drop).perform();	*/	
		
		//we can also do right click by this actions.
		
		
		
		
		

	}

}

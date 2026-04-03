package javascriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) throws Throwable {

		WebDriver driver=new ChromeDriver();
		driver.get("https://en.wikipedia.org/wiki/Main_Page");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		WebElement button=driver.findElement(By.xpath("//a[text()='Contact Wikipedia']"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		Thread.sleep(Duration.ofSeconds(3));
		//js.executeScript("window.scrollBy(0,3000)");   Random scroll
		js.executeScript("arguments[0].scrollIntoView();",button); //scroll to specific element
		Thread.sleep(Duration.ofSeconds(3));
		js.executeScript("arguments[0].click();",button);
		
		
		
		

	}

}

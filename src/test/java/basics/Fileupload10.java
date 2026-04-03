package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload10 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		driver.findElement(By.xpath(" //input[@id='file-upload']")).sendKeys("C:\\Users\\prabh\\OneDrive\\Documents\\Hi..This is text file..txt");
		driver.findElement(By.xpath("//input[@id='file-submit']")).click();

	}

}

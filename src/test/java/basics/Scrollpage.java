package basics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrollpage {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/infinite_scroll");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		Robot rob=new Robot();
		rob.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(Duration.ofSeconds(4));
		rob.keyRelease(KeyEvent.VK_PAGE_DOWN);
		
		rob.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(Duration.ofSeconds(4));
		rob.keyRelease(KeyEvent.VK_PAGE_DOWN);

	}

}

package Test1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class2Test {
	
	WebDriver driver;
	
    @Test
    public void test3(){
   	 
   	WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
   	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
    }
   
}

package Test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1Test {
	WebDriver driver;
	
     @Test
     public void test1(){
    	 
    	WebDriverManager.chromedriver().setup();
 		driver = new ChromeDriver();
    	 driver.get("https://rahulshettyacademy.com/client/#/auth/login");
 		
     }
     
     @Test
     public void test2(){
    	 
    	//WebDriverManager.chromedriver().setup();
    	 
 		driver.findElement(By.id("userEmail")).sendKeys("guffy@gmail.com");
 		driver.findElement(By.id("userPassword")).sendKeys("Adarsh@123");
 		driver.findElement(By.id("login")).click();
    	 
    	 
     }
}



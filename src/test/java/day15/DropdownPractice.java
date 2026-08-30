package day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DropdownPractice {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		
	/*	WebElement dropdown = driver.findElement(By.xpath("//select[@id='country']"));
		dropdown.click();
		
		Select s = new Select(dropdown);
		List <WebElement> data = s.getOptions();
		
		for (WebElement d:data)
		{
			System.out.println(d.getText());
		}
		
		s.selectByVisibleText("Germany");
		*/	
		Actions act =new Actions(driver);
		
		/*WebElement button=driver.findElement(By.xpath("//button[@class='dropbtn']"));
		act.moveToElement(button).build().perform();
		
		Thread.sleep(3000);
		WebElement mobile = driver.findElement(By.xpath("//a[text()='Mobiles']"));
		mobile.click();
		
		WebElement txtbox1= driver.findElement(By.xpath("//input[@id='field1']"));
		txtbox1.clear();
		txtbox1.sendKeys("Welcome");
		
		WebElement DBclick = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		act.doubleClick(DBclick).build().perform();
		*/
		
		WebElement link = driver.findElement(By.id("apple"));
		act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();
		
	}

}

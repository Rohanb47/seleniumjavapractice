package day19;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverActionDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement btn = driver.findElement(By.xpath("//button[text()='Point Me']"));
		WebElement mobiles = driver.findElement(By.xpath("//div[@class='dropdown-content']//a[text()='Laptops']"));
		
		Actions actionsObject = new Actions(driver);
		
		//actionsObject.moveToElement(men).build().perform();
		actionsObject.moveToElement(btn).build().perform();
		
		Thread.sleep(10000);
		
		mobiles.click();
		
		mobiles.getText();
		System.out.println(mobiles);
		
		driver.close();
		
//		String text = driver.findElement(By.xpath("//div[@class=\"product-productMetaInfo\"]/h3")).getText();
//		System.out.println(text);
//		
//		String text2 = driver.findElement(By.xpath("//div[@class=\"product-productMetaInfo\"]/h4")).getText();
//		System.out.println(text2);
	}

}

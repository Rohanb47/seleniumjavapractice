package day15;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestPractice {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com");
		
		WebElement searchbox=driver.findElement(By.xpath("//*[@class='gLFyf']"));
		searchbox.sendKeys("Selenium");
		
		List<WebElement> ele = driver.findElements(By.xpath("//ul[@role=\"listbox\"]//li//div[@role=\"option\"]"));
		System.out.println(ele.size());
		
		for(WebElement suggestions:ele)
		{
			if (suggestions.getText().equals("selenium interview questions"))
			{
				suggestions.click();
				break;
			}
		}
		
	}

}

package day17;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationPractice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://www.ecomdeveloper.com/demo/admin/index.php");
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		

		// Find total number of pages
		int totalPages = driver.findElements(
		        By.xpath("//ul[@class='pagination']//li")).size();

		System.out.println("Total Pages = "+totalPages);
		
		for (int p = 1; p <= totalPages; p++) 
		{
			
			if(p>1)
			{
		    // Click the page number
		    driver.findElement(
		            By.xpath("//ul[@class='pagination']//a[text()='"+p+"']")).click();

		    Thread.sleep(3000);
			}
			
		    // Find all rows on the current page
			List<WebElement> rows = driver.findElements(
                    By.xpath("//table[@id='productTable']//tbody//tr"));

            System.out.println("--------- Page " + p + " ---------");


            // Loop through each row
            for (WebElement row : rows) {

                // Read data
                String id = row.findElement(By.xpath("./td[1]")).getText();

                String name = row.findElement(By.xpath("./td[2]")).getText();

                String price = row.findElement(By.xpath("./td[3]")).getText();

                System.out.println(id + " | " + name + " | " + price);

		        // Select checkbox
		        WebElement checkbox = row.findElement(By.xpath("./td[4]//input[@type='checkbox']"));

		        if (!checkbox.isSelected()) {
		            checkbox.click();
		        }
		    }
		}
	
	}
}


package day32;

	import java.io.File;
	import java.time.Duration;
	import java.util.ArrayList;
	import java.util.List;

	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.By;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class Reporting {

	    public static void main(String[] args) {

	        WebDriver driver = null;

	        // =========================
	        // EXTENT REPORT SETUP
	        // =========================

	        String reportPath = System.getProperty("user.dir")
	                + "/reports/ShoppingTestReport.html";

	        ExtentSparkReporter sparkReporter =
	                new ExtentSparkReporter(reportPath);

	        sparkReporter.config().setReportName(
	                "Myntra Shopping Website Test Report");

	        sparkReporter.config().setDocumentTitle(
	                "Shopping Website Automation Report");

	        ExtentReports extent = new ExtentReports();

	        extent.attachReporter(sparkReporter);

	        extent.setSystemInfo("Tester", "Rohan");
	        extent.setSystemInfo("Browser", "Chrome");
	        extent.setSystemInfo("Environment", "QA");

	        ExtentTest test =
	                extent.createTest("End to End Shopping Test");


	        try {

	            // =========================
	            // LAUNCH BROWSER
	            // =========================

	            test.info("Launching Chrome browser");

	            driver = new ChromeDriver();

	            driver.manage().timeouts()
	                    .implicitlyWait(Duration.ofSeconds(10));

	            driver.manage().window().maximize();

	            test.pass("Chrome browser launched successfully");


	            // =========================
	            // OPEN WEBSITE
	            // =========================

	            driver.get("https://www.myntra.com/");

	            test.pass("Myntra website opened successfully");

	            String screenshotPath =
	                    takeScreenshot(driver, "01_HomePage");

	            test.addScreenCaptureFromPath(screenshotPath);


	            // =========================
	            // MEN MENU
	            // =========================

	            WebElement men_MenuOption = driver.findElement(
	                    By.xpath("//header[@id='desktop-header-cnt']//a[text()='Men']")
	            );

	            Actions act = new Actions(driver);

	            act.moveToElement(men_MenuOption).perform();

	            test.info("Hovered over Men menu");

	            screenshotPath =
	                    takeScreenshot(driver, "02_MenMenu");

	            test.addScreenCaptureFromPath(screenshotPath);


	            // =========================
	            // SWEATSHIRTS
	            // =========================

	            driver.findElement(By.linkText("Sweatshirts")).click();

	            test.pass("Clicked on Sweatshirts");

	            screenshotPath =
	                    takeScreenshot(driver, "03_SweatshirtsPage");

	            test.addScreenCaptureFromPath(screenshotPath);


	            // =========================
	            // FIRST PRODUCT
	            // =========================

	            driver.findElement(
	                    By.xpath("//img[@class='img-responsive']")
	            ).click();

	            test.pass("Clicked on first product");


	            // =========================
	            // SWITCH TAB
	            // =========================

	            String window2 =
	                    new ArrayList<String>(
	                            driver.getWindowHandles()
	                    ).get(1);

	            driver.switchTo().window(window2);

	            test.pass("Switched to product browser tab");


	            // =========================
	            // PRODUCT DETAILS
	            // =========================

	            String productTitle =
	                    driver.findElement(
	                            By.className("pdp-title")
	                    ).getText();

	            test.info("Product Brand: " + productTitle);

	            String productName =
	                    driver.findElement(
	                            By.className("pdp-name")
	                    ).getText();

	            test.info("Product Name: " + productName);

	            String productPrice =
	                    driver.findElement(
	                            By.className("pdp-price")
	                    ).getText();

	            productPrice =
	                    productPrice.replaceAll("[^0-9]", "");

	            test.info("Product Price: " + productPrice);


	            // =========================
	            // SELECT SIZE
	            // =========================

	            List<WebElement> buttons_Size =
	                    driver.findElements(
	                            By.className(
	                                    "size-buttons-size-button"
	                            )
	                    );

	            String productSize = "";

	            for (WebElement button : buttons_Size) {

	                button.click();

	                productSize = button.getText();

	                break;
	            }

	            test.info("Selected Product Size: " + productSize);


	            screenshotPath =
	                    takeScreenshot(driver, "04_ProductDetails");

	            test.addScreenCaptureFromPath(screenshotPath);


	            // =========================
	            // ADD TO BAG
	            // =========================

	            driver.findElement(
	                    By.xpath("//div[text()='ADD TO BAG']")
	            ).click();

	            test.pass("Product added to bag");


	            // =========================
	            // GO TO BAG
	            // =========================

	            driver.findElement(
	                    By.xpath("//span[text()='GO TO BAG']")
	            ).click();

	            test.pass("Navigated to shopping bag");


	            screenshotPath =
	                    takeScreenshot(driver, "05_ShoppingBag");

	            test.addScreenCaptureFromPath(screenshotPath);


	            // =========================
	            // CART VALIDATIONS
	            // =========================

	            test.info("Starting cart validations");


	            // Product Brand

	            String cart_ProductBrand =
	                    driver.findElement(
	                            By.className(
	                                    "itemContainer-base-brand"
	                            )
	                    ).getText();

	            if (cart_ProductBrand.contentEquals(productTitle)) {

	                test.pass(
	                        "Product Brand validation passed: "
	                                + cart_ProductBrand
	                );

	            } else {

	                test.fail(
	                        "Product Brand validation failed. Expected: "
	                                + productTitle
	                                + " but found: "
	                                + cart_ProductBrand
	                );
	            }


	            // Product Name

	            String cart_ProductName =
	                    driver.findElement(
	                            By.className(
	                                    "itemContainer-base-itemLink"
	                            )
	                    ).getText();

	            if (cart_ProductName.contentEquals(productName)) {

	                test.pass(
	                        "Product Name validation passed: "
	                                + cart_ProductName
	                );

	            } else {

	                test.fail(
	                        "Product Name validation failed. Expected: "
	                                + productName
	                                + " but found: "
	                                + cart_ProductName
	                );
	            }


	            // Product Size

	            String cart_ProductSize =
	                    driver.findElement(
	                            By.className(
	                                    "itemComponents-base-size"
	                            )
	                    ).getText();

	            cart_ProductSize =
	                    cart_ProductSize.replace("Size: ", "");

	            if (cart_ProductSize.contentEquals(productSize)) {

	                test.pass(
	                        "Product Size validation passed: "
	                                + cart_ProductSize
	                );

	            } else {

	                test.fail(
	                        "Product Size validation failed. Expected: "
	                                + productSize
	                                + " but found: "
	                                + cart_ProductSize
	                );
	            }


	            // Product Quantity

	            String cart_ProductQuantity =
	                    driver.findElement(
	                            By.className(
	                                    "itemComponents-base-quantity"
	                            )
	                    ).getText();

	            cart_ProductQuantity =
	                    cart_ProductQuantity.replace("Qty: ", "");

	            if (cart_ProductQuantity.contentEquals("1")) {

	                test.pass(
	                        "Product Quantity validation passed: "
	                                + cart_ProductQuantity
	                );

	            } else {

	                test.fail(
	                        "Product Quantity validation failed. Expected: 1"
	                                + " but found: "
	                                + cart_ProductQuantity
	                );
	            }


	            // Product Price

	            String cart_ProductPrice =
	                    driver.findElement(
	                            By.className(
	                                    "itemComponents-base-price"
	                            )
	                    ).getText();

	            cart_ProductPrice =
	                    cart_ProductPrice.replaceAll("[^0-9]", "");

	            if (cart_ProductPrice.contentEquals(productPrice)) {

	                test.pass(
	                        "Product Price validation passed: "
	                                + cart_ProductPrice
	                );

	            } else {

	                test.fail(
	                        "Product Price validation failed. Expected: "
	                                + productPrice
	                                + " but found: "
	                                + cart_ProductPrice
	                );
	            }


	            // =========================
	            // FINAL SCREENSHOT
	            // =========================

	            screenshotPath =
	                    takeScreenshot(driver, "06_FinalCart");

	            test.addScreenCaptureFromPath(screenshotPath);

	            test.pass(
	                    "End-to-End Shopping Test completed"
	            );

	        }

	        catch (Exception e) {

	            test.fail(
	                    "Test failed due to: "
	                            + e.getMessage()
	            );

	            try {

	                if (driver != null) {

	                    String screenshotPath =
	                            takeScreenshot(
	                                    driver,
	                                    "Failure_Screenshot"
	                            );

	                    test.addScreenCaptureFromPath(
	                            screenshotPath
	                    );
	                }

	            } catch (Exception screenshotException) {

	                test.fail(
	                        "Unable to capture failure screenshot"
	                );
	            }

	        }

	        finally {

	            // =========================
	            // CLOSE BROWSER
	            // =========================

	            if (driver != null) {

	                driver.quit();
	            }

	            // =========================
	            // GENERATE REPORT
	            // =========================

	            extent.flush();

	            System.out.println(
	                    "Extent Report generated at: "
	                            + reportPath
	            );
	        }
	    }


	    // =================================================
	    // SCREENSHOT METHOD
	    // =================================================

	    public static String takeScreenshot(
	            WebDriver driver,
	            String screenshotName) throws Exception {

	        String screenshotPath =
	                System.getProperty("user.dir")
	                        + "/screenshots/"
	                        + screenshotName
	                        + ".png";

	        TakesScreenshot ts =
	                (TakesScreenshot) driver;

	        File source =
	                ts.getScreenshotAs(
	                        OutputType.FILE
	                );

	        File destination =
	                new File(screenshotPath);

	        FileUtils.copyFile(
	                source,
	                destination
	        );

	        return screenshotPath;
	    }	

}

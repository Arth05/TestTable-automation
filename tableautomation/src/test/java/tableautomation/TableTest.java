package tableautomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TableTest {

	public static WebDriver driver;
	public static WebDriverWait wait;
	public static String url = "https://practicetestautomation.com/practice-test-table/";

	@Test
	public void languageFilter() {

		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value = 'Java']"))).click();

		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

		for (WebElement row : rows) {

			if (row.isDisplayed()) {

				String language = row.findElement(By.xpath("//table/tbody/tr/td[3]")).getText();
				Assert.assertEquals(language, "Java");

			}
		}
		driver.quit();
	}

	@Test
	public void levelFilter() {

		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Advanced']"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Intermediate']"))).click();

		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

		for (WebElement row : rows) {

			if (row.isDisplayed()) {

				String level = row.findElement(By.xpath("//table/tbody/tr/td[4]")).getText();
				Assert.assertEquals(level, "Beginner");

			}

		}

		driver.quit();

	}

	@Test
	public void enrollmentFilter() {

		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.elementToBeClickable(By.className("dropdown-button"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[text()='10,000+']"))).click();

		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		for (WebElement row : rows) {

			if (row.isDisplayed()) {

				String value = row.findElement(By.xpath("//table/tbody/tr/td[5]"))
						.getText();
						
				int data = Integer.parseInt(value);

				Assert.assertTrue(data >= 10000);
			}
		}

		driver.quit();
	}
	
	@Test
	public void combinedFilter() {
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//input[@value = 'Python']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//input[@value='Advanced']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//input[@value='Intermediate']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.className("dropdown-button"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//li[text()='10,000+']"))).click();
		
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		
		for (WebElement row : rows) {

			if (row.isDisplayed()) {
				
				String language = row.findElement(By.xpath("//table/tbody/tr/td[3]")).getText();
				String level = row.findElement(By.xpath("//table/tbody/tr/td[4]")).getText();
				String value = row.findElement(By.xpath("//table/tbody/tr/td[5]"))
						.getText();

				int data = Integer.parseInt(value);

				Assert.assertTrue(data >= 10000);
				Assert.assertEquals(language, "Python");
				Assert.assertEquals(level, "Beginner");
			}
			
		}

		driver.quit();
		
	}
	
	@Test
	public void noResultFilter() {
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//input[@value='Beginner']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.className("dropdown-button"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//li[text()='50,000+']"))).click();
		
		String msg = driver.findElement(By.id("noData")).getText();
		
		Assert.assertEquals(msg, "No matching courses.");
		
		driver.quit();
				
	}
	
	@Test
	public void resetButton() {
		//6
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//input[@value='Beginner']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.className("dropdown-button"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.xpath("//li[text()='50,000+']"))).click();
		wait.until(ExpectedConditions.
				elementToBeClickable(By.id("resetFilters"))).click();
		
		WebElement any = driver.findElement(By.xpath("//input[@value='Any']"));
		WebElement basic = driver.findElement(By.xpath("//input[@value='Beginner']"));
		WebElement adv = driver.findElement(By.xpath("//input[@value='Advanced']"));
		WebElement inter = driver.findElement(By.xpath("//input[@value='Intermediate']"));
		WebElement enroll = driver.findElement(By.xpath("//span[text()='Any']"));
		
		
		Assert.assertTrue(any.isSelected());
		Assert.assertTrue(basic.isSelected());
		Assert.assertTrue(adv.isSelected());
		Assert.assertTrue(inter.isSelected());
		Assert.assertEquals(enroll.getText(), "Any");
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("resetFilters")));
		
		
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

		for (WebElement row : rows) {
		    Assert.assertTrue(row.isDisplayed());
		}
		
		driver.quit();
		
	}

}

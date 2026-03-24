package seleniumframework;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsJS {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");

		//JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();

		//// Simple Alert
		driver.findElement(By.cssSelector("button[id=\"alertButton\"]")).click();

		// Alert alert = driver.switchTo().alert();

		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(4000);
		System.out.println(alert.getText());
		alert.accept();

		// Wait Time Alert
		driver.findElement(By.id("timerAlertButton")).click();
		try {

			Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
			System.out.println(alert1.getText());
			Thread.sleep(4000);
			alert1.accept();
		} catch (Exception e) {
			System.out.println("Alert not appear");

		}

		// Confirmed Alert
		driver.findElement(By.id("confirmButton")).click();
		Alert alert3 = driver.switchTo().alert();
		System.out.println(alert3.getText());
		Thread.sleep(3000);
		alert3.dismiss();

		WebElement response = driver.findElement(By.id("confirmResult"));
		System.out.println(response.getText());
		// System.out.println("This is the Tag of the current element ----- " +
		// response.getTagName());

		// Prompt Alert
		driver.findElement(By.id("promtButton")).click();
		Alert alert4 = driver.switchTo().alert();
		System.out.println(alert4.getText());
		alert4.sendKeys("Bhavna Shende");
		Thread.sleep(3000);
		alert4.accept();

		WebElement promptresponse = driver.findElement(By.id("promptResult"));
		System.out.println(promptresponse.getText());

		driver.quit();

	}

}

 package Projectforpractice.Practicejavatest;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Testmp {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(3));
		WebElement accept=w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Accept all']")));
		accept.click();
		
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame("app");
		WebElement mapsLink = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, 'maps.google.com')]")));
		//WebElement maps=w.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-text='Maps']")));
		mapsLink.click();
	
}
}
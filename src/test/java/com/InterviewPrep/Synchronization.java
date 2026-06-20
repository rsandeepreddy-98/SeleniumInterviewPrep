package com.InterviewPrep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Synchronization {

	//implicitwait, explicitwait, fluentwait.
	WebDriver driver ;
	
	@Test
	public void synchronization() {
		driver = new ChromeDriver();
		WebElement web = driver.findElement(By.xpath(""));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(2));
		w.until(ExpectedConditions.elementToBeSelected(web));
		
		Wait<WebDriver> wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(2))
				.pollingEvery(Duration.ofMillis(2))
				.ignoring(Exception.class);
				
	}
}

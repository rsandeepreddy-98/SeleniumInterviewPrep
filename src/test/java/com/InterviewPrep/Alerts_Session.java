package com.InterviewPrep;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Alerts_Session {
	WebDriver driver;

	@Test
	public void alertsInSelenium() {
		driver = new ChromeDriver();
		driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		//driver.switchTo().alert().sendKeys(null);
		
	}
}


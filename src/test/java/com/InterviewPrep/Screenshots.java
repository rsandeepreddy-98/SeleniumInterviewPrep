package com.InterviewPrep;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Screenshots {

	public WebDriver driver;
	@Test
	public void takeScreenshot() {
		driver = new ChromeDriver();
		//For IndividualElement
		WebElement element = driver.findElement(By.xpath(""));
		File f = element.getScreenshotAs(OutputType.FILE);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
	
		
		
	}
}

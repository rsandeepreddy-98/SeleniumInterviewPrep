package com.InterviewPrep;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class javaScriptExecutor {

	WebDriver driver;
	@Test
	public void scrollUsingJavaScriptExecutor() {
		driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("")).sendKeys(Keys.SHIFT,"");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.getElementByID('element id ').value = 'xyz';");
		js.executeScript("window.scrollBy(0,100);");
		
		//If you want to scroll to specific element:
		WebElement element = driver.findElement(By.id("my-element-id"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
	}
}

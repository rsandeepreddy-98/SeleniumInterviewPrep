package com.InterviewPrep;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ActionsSession {

	WebDriver driver;
	@Test
	public void actionsonUI() {
		
		driver = new ChromeDriver();
		Actions actions  = new Actions(driver);
		actions.moveToElement(null);
		actions.doubleClick();
		actions.contextClick();
		actions.dragAndDrop(null, null);
		actions.click(null);
		actions.scrollToElement(null);
		driver.get("https://the-internet.herokuapp.com/login");
		
		//For Sending the text in Capital Letters:
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(Keys.SHIFT,"sandeep");
		
		
	}
	
	@Test
	public void handlingMultipleWindows() {
		driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		String parentText = driver.findElement(By.xpath("//h3")).getText();
		System.out.println(parentText);
		driver.findElement(By.xpath("//h3/following-sibling::a")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentWindow = it.next();
		String childWindow = it.next();
		
		driver.switchTo().window(childWindow);
		String childText = driver.findElement(By.xpath("//h3")).getText();
		System.out.println(childText);
		Assert.assertNotEquals(parentText, childText);
		
	}
	
	@Test
	public void handlingMultipleWindowsUsingWhile() {

	    driver = new ChromeDriver();
	    driver.get("https://the-internet.herokuapp.com/windows");

	    String parentText = driver.findElement(By.xpath("//h3")).getText();
	    System.out.println("Parent Text: " + parentText);

	    driver.findElement(By.xpath("//h3/following-sibling::a")).click();

	    String parentWindow = driver.getWindowHandle();

	    Set<String> allWindows = driver.getWindowHandles();

	    Iterator<String> iterator = allWindows.iterator();

	    while (iterator.hasNext()) {

	        String windowId = iterator.next();

	        if (!windowId.equals(parentWindow)) {

	            driver.switchTo().window(windowId);

	            String childText = driver.findElement(By.xpath("//h3")).getText();
	            System.out.println("Child Text: " + childText);

	            Assert.assertNotEquals(parentText, childText);

	            break; // Stop after switching to the child window
	        }
	    }
	}
}

package com.InterviewPrep;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Dropdowns {
	WebDriver driver;

	@Test
	public void dropdownsInSelenium() {
		driver = new ChromeDriver();
		WebElement staticKey = driver.findElement(By.id(""));
		Select select = new Select(staticKey);
		select.selectByIndex(0);
		select.selectByVisibleText(null);
		select.selectByValue(null);
		select.selectByContainsVisibleText(null);
		select.getAllSelectedOptions();
		select.getFirstSelectedOption();
		select.getOptions();

	}
	// Dynamic dropdowns where we click on dropdown elements and select the value
	// inside the list
	// AutoSuggestive Dropdowns : where we need tp type in the dropdownfield such
	// that

	// Ex for AutoSuggestive Drodowns:
	@Test
	public void autoSuggestive() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(2000);
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("India")) {
				
				option.click();
				break;
			}
		}
		
		driver.findElement(By.xpath(null)).isEnabled();
		driver.findElement(By.xpath(null)).isDisplayed();
		driver.findElement(By.xpath(null)).isSelected();

	}

}

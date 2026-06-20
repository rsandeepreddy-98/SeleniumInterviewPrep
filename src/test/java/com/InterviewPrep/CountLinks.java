package com.InterviewPrep;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CountLinks {

	WebDriver driver;
	@Test
	public void countOfLinksInWebPage() {
		
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//List<WebElement> allLinksInPage = 
		int count = driver.findElements(By.tagName("a")).size();
		System.out.println("Count= "+count);
		
		//Links only for footer section: Limiting WebDriver scope.
		WebElement footer = driver.findElement(By.xpath("//div[@id='gf-BIG']"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		
		WebElement column = footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(column.findElements(By.tagName("a")).size());
		
		//To click on links within the same page 
		//and navigate to tab and retrive text.
		int count1 = column.findElements(By.tagName("a")).size();
		for(int i=1;i<count1;i++) {
			String click = Keys.chord(Keys.CONTROL,Keys.ENTER);
			column.findElements(By.tagName("a")).get(i).sendKeys(click);
		}
			Set<String> allwindows = driver.getWindowHandles();
			Iterator<String>it =allwindows.iterator();
			while(it.hasNext()) {
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());
			}
		
		
	}
}

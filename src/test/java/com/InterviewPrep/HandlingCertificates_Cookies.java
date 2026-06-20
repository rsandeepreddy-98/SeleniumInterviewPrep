package com.InterviewPrep;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HandlingCertificates_Cookies {

		public WebDriver driver ;
		
	@Test
	public void handleInternalCertificates() {
		ChromeOptions c = new ChromeOptions();
		c.setAcceptInsecureCerts(true);
		driver = new ChromeDriver(c);
		driver.get("");
		
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookie(null);
		driver.manage().deleteCookieNamed(null);
		
	}
}

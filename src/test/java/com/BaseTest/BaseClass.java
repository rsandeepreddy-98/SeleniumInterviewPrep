package com.BaseTest;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import om.Utilities.ReadConfig;

public class BaseClass {

	public WebDriver driver;
	public ReadConfig config = new ReadConfig();
	
	@BeforeClass
	public void setUp() {
		if(config.getBrowser().equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(config.getApplicationurl());
			
		}
	}
	
	
	@AfterClass
	public void tearDown() {
		driver.close();
	}
}

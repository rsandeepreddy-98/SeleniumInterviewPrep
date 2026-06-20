package com.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	public WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

		private By username = By.xpath("//input[@id='userEmail']");
		private By pass = By.xpath("//input[@id='userPassword']");
		private By loginButon = By.xpath("//input[@id='login']");
		
		public String enterUserName(String user) {
			driver.findElement(username).sendKeys(user);
			return user;
		}
		
		public String enterPassword(String password) {
			driver.findElement(pass).sendKeys(password);
			return password;
		}
		
		public void loginButtonClick() {
			driver.findElement(loginButon).click();
		}
		
		
}

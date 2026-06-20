package com.TestCases;

import org.testng.annotations.Test;

import com.BaseTest.BaseClass;
import com.PageObjectModel.LoginPage;

import om.Utilities.ReadConfig;

public class LoginTestCase extends BaseClass {

	ReadConfig r = new ReadConfig();
	LoginPage lp;

	@Test
	public void initialLogin() {
		lp = new LoginPage(driver);
		lp.enterUserName(r.getuserName());
		lp.enterPassword(r.getPassword());
		lp.loginButtonClick();
	}
}

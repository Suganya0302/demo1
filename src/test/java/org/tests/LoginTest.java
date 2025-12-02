package org.tests;

import org.base.Baseclass;
import org.page.LoginPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends Baseclass {
	@BeforeMethod
	public void setup() {
		initializeBrowser();
	}

	@Test
	public void testLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickLoginLink();
		loginPage.enterEmail("testuser@example.com");
		loginPage.enterPassword("Password123");
		loginPage.clickLoginButton();
		System.out.println("Login test executed successfully!");
	}

	@AfterMethod
	public void tearDown() {
		closeBrowser();
	}
}

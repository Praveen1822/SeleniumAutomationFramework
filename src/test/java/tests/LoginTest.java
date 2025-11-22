package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void validLoginTest() {
		LoginPage loginpage = new LoginPage(driver);

		loginpage.enterUsername("8186856045");
		loginpage.enterPassword("pravi1822");
		loginpage.clickOnLogin();

		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Facebook");
	}

}

package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

	@Test
	public void SuccessfulResgistration() {
		RegistrationPage registrationpage = new RegistrationPage(driver);
		registrationpage.newUser();

	}

}

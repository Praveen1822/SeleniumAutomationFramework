package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
//Declaring Webdriver
	WebDriver driver;

	By createNewAccount = By.xpath("//a[text()='Create new account']");

	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
	}

	public void newUser() {
		driver.findElement(createNewAccount).click();
	}

}

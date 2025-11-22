package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;

	By usernameText = By.id("email");
	By passwordText = By.id("pass");
	By loginButton = By.xpath("//button[text()='Log in']");

	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUsername(String username) {
		driver.findElement(usernameText).sendKeys(username);
	}

	public void enterPassword(String password) {
		driver.findElement(passwordText).sendKeys(password);
	}

	public void clickOnLogin() {
		driver.findElement(loginButton).click();
	}

}

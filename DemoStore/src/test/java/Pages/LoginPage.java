package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginPage {
	WebDriver driver;
	By LoginBtn = By.id("login2");
	By LoginUserName = By.id("loginusername");
	By LoginPassword = By.id("loginpassword");
	By ClkLoginBtn = By.xpath("//button[text()='Log in']");
	

	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	@Test
	public void LoginFill() throws Exception {
		Thread.sleep(1000);
		WebElement clickLoginBtn = driver.findElement(LoginBtn);
		Thread.sleep(3000);
		clickLoginBtn.click();
		Thread.sleep(1000);
		WebElement clickusername = driver.findElement(LoginUserName);
		Thread.sleep(1000);
		clickusername.sendKeys("sa12301@gmail.com");
		Thread.sleep(1000);
		WebElement clickloginpassword = driver.findElement(LoginPassword);
		Thread.sleep(1000);
		clickloginpassword.sendKeys("12345");
		WebElement loginBtn = driver.findElement(ClkLoginBtn);
		Thread.sleep(1000);
		loginBtn.click();
		Thread.sleep(2000);
	}
}

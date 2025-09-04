package Pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class SignUpPage {
	WebDriver driver;
	By signUpBtn = By.id("signin2");
	By signUserName = By.id("sign-username");
	By signPassword = By.id("sign-password");
	By ClksignBtn = By.xpath("//button[text()='Sign up']");


	public SignUpPage(WebDriver driver) {
		this.driver=driver;
	}

	@Test
	public void SignUpbutton() throws Exception {
		//		Thread.sleep(3000);
		WebElement SignUpClick= driver.findElement(signUpBtn);
		Thread.sleep(1000);
		SignUpClick.click();
	}
	public void SignUpFill() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement userName= driver.findElement(signUserName);
		Thread.sleep(2000);
		userName.sendKeys("sa12301@gmail.com");
		WebElement userPassword =driver.findElement(signPassword);
		Thread.sleep(2000);
		userPassword.sendKeys("12345");
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement signBtn = driver.findElement(ClksignBtn);
		Thread.sleep(2000);
		signBtn.click();
		Thread.sleep(3000);
		Alert a =driver.switchTo().alert();
		a.accept();
	}

	
}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LogOutPage {
	WebDriver driver;
	public LogOutPage(WebDriver driver) {
		this.driver=driver;
	}
	By Logout =By.id("logout2");
  @Test
  public void OrderLogOut() {
	driver.findElement(Logout).click(); 
  }
}

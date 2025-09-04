package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class CartPage {
	WebDriver driver;
	By NavCart = By.id("cartur");
	By placeOrderbtn = By.xpath("//button[text()='Place Order']");
	By Name = By.id("name");
	By Country = By.id("country");
	By City = By.id("city");
	By Card = By.id("card");
	By Month = By.id("month");
	By Year = By.id("year");
	By purchaseOrder= By.xpath("//button[text()='Purchase']");
	By OrderOK= By.xpath("//button[text()='OK']");



	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	@Test
	public void NavigationBarCart() {
		driver.findElement(NavCart).click();
	}
	public void ClickPlaceOrder() {
		driver.findElement(placeOrderbtn).click();
	}

	public void UserForm() throws Exception {
		WebElement userName=driver.findElement(Name);
		userName.sendKeys("Saravanan");
		WebElement userCountry=driver.findElement(Country);
		userCountry.sendKeys("India");
		WebElement userCity=driver.findElement(City);
		userCity.sendKeys("Salem");
		WebElement userCard=driver.findElement(Card);
		userCard.sendKeys("1620 2004 1764 4352");
		WebElement givenMonth=driver.findElement(Month);
		givenMonth.sendKeys("12");
		WebElement givenYear=driver.findElement(Year);
		givenYear.sendKeys("2005");
		Thread.sleep(2000);
		driver.findElement(purchaseOrder).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
		driver.findElement(OrderOK).click();

	}


}

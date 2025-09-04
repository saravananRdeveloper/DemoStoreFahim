package Pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AddToCart {
	WebDriver driver;
	By select = By.xpath("//img[@src=\"imgs/galaxy_s6.jpg\"]");
	By AddItems = By.xpath("//a[text()='Add to cart']");

	public AddToCart(WebDriver driver) {
		this.driver=driver;
	}
	@Test
	public void imageClick() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement img = driver.findElement(select);
		Thread.sleep(2000);
		img.click();
	}
	public void ItemAddToCart() throws Exception {
		WebElement atcbtn = driver.findElement(AddItems);
		Thread.sleep(2000);
		atcbtn.click();
		
		Thread.sleep(2000);
		Alert a1=driver.switchTo().alert();
		Thread.sleep(2000);
		a1.accept();
	}
}

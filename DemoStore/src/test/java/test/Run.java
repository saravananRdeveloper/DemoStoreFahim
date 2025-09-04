package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.AddToCart;
import Pages.CartPage;
import Pages.LogOutPage;
import Pages.LoginPage;
import Pages.SignUpPage;

public class Run {
	WebDriver driver;
  @Test(priority = 1)
  public void SignUp() throws Exception  {
	 SignUpPage sup = new SignUpPage(driver);
	 sup.SignUpbutton();
	 sup.SignUpFill();
  }
  @Test(priority = 2)
  public void Login() throws Exception  {
	  LoginPage lgp = new LoginPage(driver);
	  Thread.sleep(2000);
	  lgp.LoginFill();
  }
  @Test(priority = 3)
  public void ItemsAddToCart() throws Exception {
	  AddToCart addCart = new AddToCart(driver);
	  Thread.sleep(2000);
	  addCart.imageClick();
	  Thread.sleep(2000);
	  addCart.ItemAddToCart();
  }
  
  @Test(priority = 4)
  public void ItemCartPage() throws Exception{
	  CartPage cPage = new CartPage(driver);
	  cPage.NavigationBarCart();
	  cPage.ClickPlaceOrder();
	  cPage.UserForm();
  }
  @Test(priority = 5)
  public void appLogOut() throws Exception {
	  LogOutPage LogOut = new LogOutPage(driver);
	  Thread.sleep(3000);
	  LogOut.OrderLogOut();
  }
  
  @BeforeTest
  public void beforeTest() throws Exception{
	  driver = new ChromeDriver();
	  driver.get("https://demoblaze.com/");
	  driver.manage().window().maximize();
	  
  }

  @AfterTest
  public void afterTest() throws Exception {
	  Thread.sleep(5000);
	  driver.close();
  }
}

package pagepkg;

import java.io.File;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PCmuscle {
	
WebDriver driver;
@FindBy(xpath="/html/body/div[1]/store-header/div/div/h1/a/img")
WebElement logo;
public void logoVerification() {
	boolean log=logo.isDisplayed();
	Assert.assertTrue(log);
}

	
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20151618404578__header\"]/store-header/div/div/div/div/a[2]")
	WebElement acc;
	public void accLogin() throws Exception {
		Thread.sleep(2000);
		acc.click();
	}
	
	@FindBy(id="customer[email]")
	WebElement email;
	@FindBy(id="customer[password]")
	WebElement password;
	@FindBy(xpath="//*[@id=\"customer_login\"]/button")
	WebElement login;
	public void Login(String usrnm, String pswd) {
		email.clear();
		email.sendKeys(usrnm);
		password.clear();
		password.sendKeys(pswd);
	}
	public void LoginButton() {
		login.click();
	}
	
	public void screenShot() throws Exception {
		Thread.sleep(2000);
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("./ss/screenst.png"));
	}
	
	public void Scroll() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
	}
	
	public PCmuscle(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

}




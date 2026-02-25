package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utilss.AndroidUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class HomePage extends AndroidUtils{
	public AndroidDriver driver;
	public HomePage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
	}
	@AndroidFindBy(xpath="//android.widget.TextView[@text='']")
	private WebElement direction;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Maps']")
	private WebElement maps;
	
	@AndroidFindBy(xpath="//.[@text='WHILE USING THE APP']")
	private WebElement allowlocate;
	
	@AndroidFindBy(xpath="//.[@text='DENY']")
	private WebElement allowlocate1;
	//While using the app
	//WHILE USING THE APP
	@AndroidFindBy(xpath="//android.widget.TextView[@text='Dashboard']")
	private WebElement dBMenu;
	
	@AndroidFindBy(xpath="//android.view.View[@content-desc=\"Google Map\"]/android.view.View[1]")
	private WebElement locationicon;
	
	
	
	public void swiping() {
		WebElement ele = driver.findElement(By.xpath("//.[@text='MULLKATTAMMA TEMPLE']"));
		swipeIng(ele, "left");
		driver.findElement(By.xpath("//android.widget.TextView[0]")).click();
	}
	
	public void ClickDirectionIcon() {
		direction.click();
	}
	public void allowLocation() {
		allowlocate.click();
	}
	
	public void Maps() {
		maps.click();
	}
	
	public void allowLocation1() {
		allowlocate1.click();
	}
//	public dbPage dashBoardMenu() {
//		dBMenu.click();
//		return new dbPage(driver);
//	}
//	
	public void waiting() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Dashboard']")));
	}
	public void waiting123() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.view.View[@content-desc=\\\"Google Map\\\"]/android.view.View[1]")));
	}
	
	
	//Booking
	public void ClickLocationIcon() {
		locationicon.click();
	}
	
}

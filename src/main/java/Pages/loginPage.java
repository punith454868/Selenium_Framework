package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utilss.AndroidUtils;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class loginPage extends AndroidUtils {
	
	public AndroidDriver driver;
	public String OTP;
	public loginPage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
	}
	@AndroidFindBy(id="android:id/button1")
	private WebElement alertMsg;
	
	@AndroidFindBy(xpath="//android.widget.EditText[1]")
	private WebElement phoneNumber;
	
	@AndroidFindBy(xpath="//.[@text='SEND VERIFICATION CODE']")
	private WebElement verificationButton;
	
	
	@AndroidFindBy(xpath="//android.view.View[1]")
	private WebElement reCaptcha;
	
	@AndroidFindBy(id="android:id/message_text")
	private WebElement otpMsg;
	//android:id/big_text
	//android:id/message_text
	@AndroidFindBy(xpath="//.[@text='Enter your OTP']")
	private WebElement otpEnter;
	
	@AndroidFindBy(xpath="//.[@text='CONFIRM VERIFICATION CODE']")
	private WebElement verificationOtp;
	
	//Signup page
	
	@AndroidFindBy(xpath="//.[@text=' LastName']")
	private WebElement last;
	
	@AndroidFindBy(xpath="//.[@text=' FirstName']")
	private WebElement first;
	
	@AndroidFindBy(xpath="//.[@text='E-mail ID']")
	private WebElement email;
	
	@AndroidFindBy(xpath="//.[@text='Signup']")
	private WebElement signup;
	
	
	
	public void ClickOKAlert() {
		alertMsg.click();
	}
	
	public void EnterPhoneNumber(String number) {
		
		phoneNumber.sendKeys(number);
		driver.hideKeyboard();
		
	}
	
	public void sendVerificationNumber() {
		verificationButton.click();
	}
	
	public void SelectRecaptcha() {
		reCaptcha.click();
	}
	
	public void getOtp(String txt) {
		OTP=otpMsg.getText().split(" "+txt)[0];
		System.out.println(OTP);
		driver.navigate().back();
	}
	public void enterOtp(String password) {
		otpEnter.sendKeys(password);
	}
	
	public HomePage VerificationButton() {
		verificationOtp.click();
		return new HomePage(driver);
	}
	//SignUp
	public void firstName(String name) {
		first.sendKeys(name);
	}
	
	public void lastName(String name) {
		last.sendKeys(name);
	}
	
	public void enterMail(String name) {
		email.sendKeys(name);
	}
	
	public void clickSignup() {
		signup.click();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void switchmsg() {
		Activity activity=new Activity("com.atomz.app", "com.atomz.app.MainActivity");
		driver.startActivity(activity);
		}
	
	
	public void waiting1() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Enter your phone number']")));
	}
}




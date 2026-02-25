package atomzAutomation.AtomzAutomation;

import org.testng.annotations.Test;

import Pages.HomePage;
import Pages.dbPage;
import Pages.loginPage;

public class FunctionalityTest extends BaseConfig{
	
	@Test(priority = 1)
	public void ChargerBooking() throws InterruptedException {
		loginPage loginnpage=new loginPage(driver);
		loginnpage.ClickOKAlert();
		loginnpage.waiting1();
		loginnpage.EnterPhoneNumber(prop.getProperty("PhoneNumber"));
		
//		loginnpage.waiting1();
//		loginnpage.EnterPhoneNumber(prop.getProperty("PhoneNumber"));
//		loginnpage.sendVerificationNumber();
//		loginnpage.enterOtp(prop.getProperty("password"));
//		HomePage homepage = loginnpage.VerificationButton();
//		homepage.allowLocation();
	}

	
	


}

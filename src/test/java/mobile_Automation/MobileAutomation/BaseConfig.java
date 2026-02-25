package atomzAutomation.AtomzAutomation;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.loginPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BaseConfig {
	protected AndroidDriver driver;
	//protected loginPage loginnpage;
	public AppiumDriverLocalService service;
	FileInputStream fis;
	protected Properties prop;
	@BeforeClass
	public void Conf() throws MalformedURLException, IOException {
		prop=new Properties();
		fis= new FileInputStream(System.getProperty("user.dir")+"//src//main//java//atomzAutomation//AtomzAutomation//data.properties");
		prop.load(fis);
		
		
//		service=new AppiumServiceBuilder().withAppiumJS(new File("//usr//lib//node_modules//appium//lib//main.js")).withIPAddress("127.0.0.1")
//				.usingPort(4723).build();
//				service.start();
		UiAutomator2Options options=new UiAutomator2Options();
		options.setChromedriverExecutable("/home/navadhiti/Downloads/chromedriver_linux64/chromedriver");
		options.setDeviceName(prop.getProperty("DeviceName"));
		options.setApp("add App path");
		
		driver=new AndroidDriver(new URL("http://127.0.1.1:4723"), options);
		//loginnpage = new loginPage(driver);
		//formpage=new FormPage(driver);
	}
		
		
		
		@AfterClass
	public void tearDown() {
		driver.quit();
		//service.stop();
	}
}

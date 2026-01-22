package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.AppiumBy;
import pages.HomePage;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.*;
import java.net.URL;

public class HomePageTest {

	private AndroidDriver driver; // Appium driver
	private HomePage homePage; // Page Object for HomePage

	@BeforeClass
	public void setUp() throws Exception {

		String apkPath = System.getProperty("user.dir") + "/src/test/resources/ApiDemos-debug.apk";

		// set desired capabilities
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Android Emulator");
		caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
		caps.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
		caps.setCapability(MobileCapabilityType.APP, apkPath);

		// Initialize AndroidDriver
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

		homePage = new HomePage(driver);
	}

	@Test
    // Tap the Accessibility button
	public void accessibilityPageOpens() {
		homePage.tapAccessibilityButton();

		// Verify that Accessibility page is displayed
		Assert.assertTrue(driver.findElement(AppiumBy.accessibilityId("Accessibility Node Provider")).isDisplayed(),
				"Accessibility page not opened");
	}

	@AfterClass
	public void tearDown() {
		// Quit the driver and close the Appium session to free resources
		if (driver != null)
			driver.quit();
	}
}

package pages;

import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class HomePage {
	
	// Mobile Driver instance

    private AndroidDriver driver;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }
    
    //locators
    
    private By AccessibilityButton = AppiumBy.accessibilityId("Accessibility");

    //actions

    public void tapAccessibilityButton() {
        driver.findElement(AccessibilityButton).click();
    }
}

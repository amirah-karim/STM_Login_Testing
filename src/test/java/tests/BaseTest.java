package tests;

import java.net.URL;
import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;




public class BaseTest {

    protected AndroidDriver driver;

    @BeforeTest
    public void setup() throws Exception {

        String appiumServerUrl = "http://127.0.0.1:4723";

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setAutomationName("UiAutomator2")
                .setApp("C:/Users/amirah.karim/IdeaProjects/AppiumTest/apps/STMv021803_dark.apk");

        driver = new AndroidDriver(new URL(appiumServerUrl), options);

        driver.setSetting("enforceXPath1", true);
    }

    public WebElement waitForClickable(By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
}

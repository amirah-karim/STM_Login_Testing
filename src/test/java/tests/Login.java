package tests;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login extends BaseTest{

    @Test
    public void InvalidCredential(){

        //Setup IP address
        SettingsPage();

        //Enter ISSI
        waitForClickable(AppiumBy.id("my.com.questrans.stm:id/txtId"),10).sendKeys("12345");

        //fill in password
        driver.findElement(AppiumBy.id("my.com.questrans.stm:id/txtPasswd")).sendKeys("123");

        //click on Login button
        driver.findElement(AppiumBy.id("my.com.questrans.stm:id/mbLogin")).click();

        //Get Text value
        String actualText = driver.findElement(
                AppiumBy.xpath("//android.widget.Toast[@text=\"Login failed: Incorrect User ID or Password\"]")
        ).getText();

        //Compare the text match as expected
        Assert.assertEquals(actualText, "Login failed: Incorrect User ID or Password");

    }

    @Test
    public void ValidCredential() {


        //Enter ISSI
        waitForClickable(AppiumBy.id("my.com.questrans.stm:id/txtId"),10).sendKeys("3204225");

        //fill in password
        driver.findElement(AppiumBy.id("my.com.questrans.stm:id/txtPasswd")).sendKeys("123456");

        //click on Login button
        driver.findElement(AppiumBy.id("my.com.questrans.stm:id/mbLogin")).click();

        //allow strafon settings
        AllowSettings();
     }

    public void SettingsPage() {

        //Click on setting icon
        driver.findElement(AppiumBy.id("my.com.questrans.stm:id/mbSettings")).click();

        //Click on Server IP
        waitForClickable(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Server IP\")"),10).click();

        //Input IP
        waitForClickable(AppiumBy.className("android.widget.EditText"),10).sendKeys("10.169.2.150");

        //Click OK Button
        driver.findElement(AppiumBy.id("android:id/button1")).click();

        //Back to Login Page
        driver.findElement(AppiumBy.accessibilityId("Navigate up")).click();
    }

    public void AllowSettings(){
        waitForClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"),10).click();
        waitForClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"),10).click();
        waitForClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"),10).click();
        waitForClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button"),10).click();
        waitForClickable(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button"),10).click();
    }

}

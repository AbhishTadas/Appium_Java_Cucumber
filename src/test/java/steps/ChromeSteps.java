package steps;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utils.LoggerUtil;

public class ChromeSteps {
    private AndroidDriver driver;

    /**
     * Opens Chrome browser on the Android emulator.
     * @throws Exception if driver creation or interaction fails
     */
    @Given("I open Chrome on Android Emulator")
    public void iOpenChromeOnAndroidEmulator() throws Exception{
        LoggerUtil.log("Creating driver");
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName","Android");
        caps.setCapability("appium:deviceName","emulator-5554");
        //caps.setCapability("appium:appPackage","com.android.chrome");
        //caps.setCapability("appium:appActivity","com.google.android.apps.chrome.Main");
        caps.setCapability("appium:automationName","UiAutomator2");

        driver = new AndroidDriver(
                new URL("http://"+ConfigReader.get("appium.server.ip")+":"+ConfigReader.get("appium.server.port")+"/"),caps);
        while(driver.getSessionId()==null) {
            Thread.sleep(1000);
        }
        LoggerUtil.log("Driver created");
        
        LoggerUtil.log("Opening Chrome");
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Chrome']")).click();
        Thread.sleep(10000); 
        LoggerUtil.log("Chrome opened");
    }

    @Then("Verify Chrome is opened")
    public void verifyChromeIsOpened() {
        LoggerUtil.log("Verifying Chrome is opened");
        if(driver.findElement(By.id("com.android.chrome:id/search_box_text")).isDisplayed()) {
            LoggerUtil.log("Chrome is opened successfully");
        } else {
            LoggerUtil.log("Failed to open Chrome");
        }
        driver.quit();
    }
    
}

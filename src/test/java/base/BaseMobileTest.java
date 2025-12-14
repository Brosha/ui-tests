package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;
import java.time.Duration;

public class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUpMobile() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Pixel_6");

        String apkPath = System.getProperty("user.dir") + "\\apps\\org.wikipedia.apk";
        options.setApp(apkPath);

        options.setAppPackage("org.wikipedia");
        options.setAppActivity("org.wikipedia.main.MainActivity");

        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        options.setCapability("adbExecTimeout", 120000);
        options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
        options.setCapability("uiautomator2ServerInstallTimeout", 60000);

        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("disableWindowAnimation", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        skipOnboardingIfPresent();
    }

    protected void skipOnboardingIfPresent() {
        try {
            driver.findElement(By.id("org.wikipedia:id/fragment_onboarding_skip_button")).click();
        } catch (NoSuchElementException ignored) {
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDownMobile() {
        if (driver != null) {
            driver.quit();
        }
    }
}


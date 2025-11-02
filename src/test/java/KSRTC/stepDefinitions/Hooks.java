package KSRTC.stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import static KSRTC.Base.baseTests.driver;
import static KSRTC.Base.baseTests.props;

public class Hooks {

    @Before
    public void openBrowser() throws IOException {

        FileInputStream file = new FileInputStream(new File("src/main/java/KSRTC/properties/configurations.properties"));
        props.load(file);

        String browser = props.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {

            // ✅ Clear driver cache (like you requested)
            WebDriverManager.chromedriver().clearDriverCache().clearResolutionCache().setup();

            ChromeOptions options = new ChromeOptions();
            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("edge")) {

            // ✅ Same style for Edge WebDriver cache
            WebDriverManager.edgedriver().clearDriverCache().clearResolutionCache().setup();

            EdgeOptions options = new EdgeOptions();
            driver = new EdgeDriver(options);

        } else {
            System.out.println("⚠ Browser in config is not supported.");
        }

        driver.manage().window().setSize(new Dimension(1024, 768));
        driver.get(props.getProperty("url"));
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}

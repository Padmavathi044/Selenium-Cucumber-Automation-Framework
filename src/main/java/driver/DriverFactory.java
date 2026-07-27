package driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import constants.FrameworkConstants;
import io.github.bonigarcia.wdm.WebDriverManager;
import managers.TestConfigurationManager;

public class DriverFactory {

    private DriverFactory() {
    }

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver() {

        String browser = TestConfigurationManager.getConfiguration("Browser");
        String url = TestConfigurationManager.getConfiguration("URL");
        String timeoutValue =TestConfigurationManager.getConfiguration("Timeout");

        int timeout = Integer.parseInt(
                timeoutValue == null ? "10" : timeoutValue
        );
        switch (browser.toLowerCase()) {

        case FrameworkConstants.CHROME:

            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver());
            break;

        case FrameworkConstants.EDGE:

            WebDriverManager.edgedriver().setup();
            driver.set(new EdgeDriver());
            break;

        case FrameworkConstants.FIREFOX:

            WebDriverManager.firefoxdriver().setup();
            driver.set(new FirefoxDriver());
            break;

        default:

            throw new RuntimeException("Browser not supported : " + browser);

        }

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(timeout));

        getDriver().get(url);

    }

    public static WebDriver getDriver() {

        return driver.get();

    }

    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();

            driver.remove();

        }

    }

}
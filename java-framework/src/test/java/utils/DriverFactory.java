package utils;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class DriverFactory {
    // ThreadLocal Driver
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Initialize Driver
   /* public static void initDriver() {
        WebDriverManager.chromedriver().setup();
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.set(webDriver);
    }*/
    public static void initDriver(){
        String browser =
                System.getProperty("browser", ConfigReader.getProperty("browser"));
        WebDriver webdriver;

        if(browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            webdriver = new FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            webdriver = new ChromeDriver();
        }

        webdriver.manage().window().maximize();
        driver.set(webdriver);
    }
    // get driver
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Quit Driver
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}

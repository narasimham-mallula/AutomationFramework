package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
    }
     public void click (By locator){
        driver.findElement(locator).click();
     }

     public void type (By locator, String text){
        driver.findElement(locator).sendKeys(text);
     }
     public String getText (By locator){
        return driver.findElement(locator).getText();
     }
     public boolean isDisplayed(By locator){
         try {
             return waitForElementVisible(locator);
         } catch (Exception e) {
             return false;
         }
     }

     public Boolean waitForElementVisible(By locator){
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public Boolean waitForElementClickable(By locator){
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

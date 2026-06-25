package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By username = By.id("input-email");
    private final By password = By.id("input-password");
    private final By submit  = By.xpath("//input[@type='submit']");
    private final By loginWarningMessage = By.cssSelector(".alert.alert-danger");

    public boolean isLoginPageDisplayed(){
        try{
            return driver.getTitle().contains("Account Login");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public AccountPage performLogin(String email, String pWord){
        type(username,email);
        type(password,pWord);
        click(submit);
        return new AccountPage();
    }
    public boolean isLoginWarningDisplayed() {
        return waitForElementVisible(loginWarningMessage);
    }
}

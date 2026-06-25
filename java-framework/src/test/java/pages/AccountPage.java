package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class AccountPage extends BasePage {
    private final By myAccountHeader = By.xpath("//h2[text()='My Account']");
    private final By logoutButton = By.xpath("(//a[text()='Logout'])[2]");

    public boolean isMyAccountHeaderTextDisplayed(){
        try {
            return getText(myAccountHeader).contains("My Account");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isLogoutButtonDisplayed(){
        try {
            return isDisplayed(logoutButton);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By myAccountDropDown = By.xpath("//a[@title='My Account']");
    private final By loginButton = By.xpath("//a[text()='Login']");

    public void openApplication(String url) {
        driver.get(url);
    }

    public boolean isHomePageDisplayed() {
        try {
            return driver.getTitle().contains("Your Store");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public LoginPage navigateToLoginPage() {
        click(myAccountDropDown);
        click(loginButton);
        return new LoginPage();
    }
}

package stepDefinitions;
import config.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.JsonUtils;

public class LoginSteps {
    HomePage homepage;
    LoginPage loginpage;
    AccountPage accountPage;

    @Given("user launches the application")
    public void user_launches_the_application() {
        homepage = new HomePage();
        homepage.openApplication(ConfigReader.getProperty("url"));
        Assert.assertTrue(homepage.isHomePageDisplayed());
    }

    @Given("user navigate to loginpage")
    public void user_navigate_to_loginpage() {
        loginpage = homepage.navigateToLoginPage();
        Assert.assertTrue(loginpage.isLoginPageDisplayed());
    }

    @When("user logsin using {string}")
    public void user_logsin_using(String userType) {
        String email = JsonUtils.getTestData(userType,"email");
        String password = JsonUtils.getTestData(userType,"password");
        accountPage = loginpage.performLogin(email,password);
    }

    @Then("user should see proper login result for {string}")
    public void user_should_see_proper_login_result(String userType) {

        if(userType.equalsIgnoreCase("validUser")){
            Assert.assertTrue(accountPage.isLogoutButtonDisplayed());
            //Assert.assertFalse(accountPage.isLogoutButtonDisplayed());
        }else{
            Assert.assertTrue(loginpage.isLoginWarningDisplayed());
        }
    }
}

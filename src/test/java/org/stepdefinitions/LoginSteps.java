package org.stepdefinitions;

import org.base.BaseClass;
import org.pages.LoginPage;
import io.cucumber.java.en.*;

public class LoginSteps extends BaseClass {
    LoginPage login;

    @Given("user launches the browser")
    public void user_launches_the_browser() {
        launchBrowser();
    }

    @When("user opens the DemoWebShop website")
    public void user_opens_the_demo_web_shop_website() {
        
    }

    @When("user clicks on the login link")
    public void user_clicks_on_the_login_link() {
        login = new LoginPage(driver);
        login.clickLoginLink();
    }

    @When("user enters {string} and {string}")
    public void user_enters_and(String email, String password) {
        login.enterEmail(email);
        login.enterPassword(password);
    }

    @When("user clicks the login button")
    public void user_clicks_the_login_button() {
        login.clickLoginButton();
    }

    @Then("user should see the account home page")
    public void user_should_see_the_account_home_page() {
        boolean isLoggedIn = login.isLogoutDisplayed();
        if (isLoggedIn) {
            System.out.println(" Login Successful");
        } else {
            System.out.println(" Login Failed");
        }
        closeBrowser();
    }
}
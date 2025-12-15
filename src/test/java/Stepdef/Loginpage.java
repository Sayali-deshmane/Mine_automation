package Stepdef;

import Library_files.Driverfactory;
import Library_files.Utilityclass;
import Pom.Checkout;
import Pom.Home;
import Pom.Login;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class Loginpage {
    Login l=new Login(Driverfactory.driver);
    Home h=new Home(Driverfactory.driver);
   Checkout c=new Checkout(Driverfactory.driver);


    @Given("user is on login page")
    public void userIsOnLoginPage() throws IOException {
      String urlvalue= Utilityclass.getPFData("URL");
        Driverfactory.driver.get(urlvalue);
    }

    @When("user enter username v {string}")
    public void userEnterUsernameV(String userkey) throws IOException {
        String uservalue=Utilityclass.getPFData(userkey);
        l.setUser(uservalue);

    }

    @When("user enter password  v {string}")
    public void userEnterPasswordV(String passkey) throws IOException {
        String passval=Utilityclass.getPFData(passkey);
        l.setPassword(passval);
    }


    @And("user click on login button")
    public void userClickOnLoginButton() {
        l.clickLoginButton();
    }


    @And("validate with logo")
    public void validateWithLogo() {
        l.islogo();
    }

    @When("user click on add to cart product")
            public void userClickOnAddToCartProduct()
    {
        h.click_add_to_cart_product();
    }

    @When("user click on buy now")
    public void user_click_on_buy_now() {
        h.click_buy_button();
    }

    @Then("user is on cart page")
    public void user_is_on_cart_page() {
        h.logo();
    }

    @And("wait for {int} second")
    public void waitForSecond(Integer timeInSec) throws InterruptedException
    {
        Thread.sleep(timeInSec*3000);
    }
    @When("user click on checkout button")
    public void user_click_on_checkout_button() throws InterruptedException {
        h.click_add_to_cart_product();
        Thread.sleep(3000);
        h.click_buy_button();
        c.buttonclick();
    }
    @When("user fill the first name")
    public void user_fill_the_first_name() {
        c.enterfname("sayali");
    }
    @When("user fill the last name")
    public void user_fill_the_last_name() {
        c.enterlname("nhi");

    }
    @When("user is on postal code")
    public void user_is_on_postal_code() {
        c.enterpin("123456");
    }
    @Then("user click on continue button")
    public void user_click_on_continue_button() {
        c.con();
    }

    @And("user click on finish button")
    public void userClickOnFinishButton() {
        c.finish();
    }

    @And("check logo is prsesnt")
    public void checkLogoIsPrsesnt() {
        c.lastlogo();
    }
}

package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Login {
        @FindBy(xpath = "//input[@id='user-name']")
        private WebElement userName;
        @FindBy (xpath = "//input[@id='password']")
        private WebElement password;
        @FindBy (xpath = "//input[@id='login-button']")
        private WebElement login;
        @FindBy (xpath = "//div[@class='app_logo']")
        private WebElement logo;

        public Login(WebDriver driver) {
            PageFactory.initElements(driver, this);
        }
        public void setUser(String user) {

            userName.sendKeys(user);
        }
        public void setPassword(String passw)
        {
            password.sendKeys(passw);
        }
        public void  clickLoginButton()
        {
            login.click();
        }
        public void islogo()
        {
            logo.isDisplayed();
           String log= logo.getText();
           System.out.println(log);
          // Assert.assertTrue(log.contains("Swag Lab"));
            Assert.assertEquals(log,"Swag Labs");
        }
    }


package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkout {
    @FindBy (xpath = "//button[@id='checkout']")
    private WebElement checkoutbutton;
    @FindBy (xpath = "//input[@id='first-name']")
    private WebElement firstname;
    @FindBy (xpath = "//input[@id='last-name']")
    private WebElement lastname;
    @FindBy (xpath = "//input[@id='postal-code']")
    private WebElement pin;
    @FindBy (xpath = "//input[@id='continue']")
    private WebElement continuebutton;
    @FindBy (xpath = "//button[@id='finish']")
    private WebElement finishbutton;
    @FindBy (xpath = "//img[@class='pony_express']")
    private WebElement lastlogovalidation;

    public Checkout(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
  public void buttonclick()
  {
      checkoutbutton.click();
  }
  public void enterfname(String first)
    {
        firstname.sendKeys(first);
    }
    public void enterlname(String last)
    {
        lastname.sendKeys(last);
    }
    public void enterpin(String postal)
    {
        pin.sendKeys(postal);
    }
    public void con()
    {
        continuebutton.click();
    }
    public void finish()
    {
        finishbutton.click();
    }
    public void lastlogo()
    {
       boolean l= lastlogovalidation.isDisplayed();
        System.out.println(l);
        Assert.assertTrue(lastlogovalidation.isDisplayed());
    }
}

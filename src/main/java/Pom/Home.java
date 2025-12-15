package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Home {
    @FindBy (xpath = "//button[@id='add-to-cart-sauce-labs-bike-light']")
    WebElement product;
    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    WebElement buybutton;
    @FindBy (xpath = "//div[@class='app_logo']")
    WebElement checkoutlogo;

    public  Home(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void  click_add_to_cart_product()
    {
        product.click();
    }
    public void  click_buy_button()
    {
        buybutton.click();
    }

    public void logo()
    {
        System.out.println(checkoutlogo.isDisplayed());
        String clogo= checkoutlogo.getText();
        System.out.println(clogo);
        Assert.assertTrue(checkoutlogo.isDisplayed());
    }
}

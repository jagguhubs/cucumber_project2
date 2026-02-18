package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//input[@placeholder='Username']")
    WebElement user_field;

    @FindBy(xpath="//input[@type='password']")
    WebElement pass_field;

    @FindBy(xpath="//button[@type='submit']")
    WebElement sub_field;

    @FindBy(xpath="//p[text()='ForgotPassword']")
    WebElement forgetPasswordLink;

    @FindBy(xpath="//a[text()='Logout']")
    WebElement logout_button;

    @FindBy(xpath="//p[@class='oxd-userdropdown-name']")
    WebElement user_dropdown;

    @FindBy(xpath="//img[@class='oxd-userdropdown-img']")
    WebElement profile_picture;

    @FindBy(xpath="//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    WebElement error_message;

    public void enterUsername(String user) {
        user_field.clear();
        user_field.sendKeys(user);
    }

    public void enterPassword(String pass) {
        pass_field.clear();
        pass_field.sendKeys(pass);
    }

    public void clickLogin() {
        sub_field.click();
    }

    public boolean isLoginSuccessful(){
        return profile_picture.isDisplayed();
    }

    public String getErrorMessage(){
        return error_message.getText();
    }

    public void clickForgotPassword() {
        forgetPasswordLink.click();
    }

    public void openDropdown() {
        user_dropdown.click();
    }

    public void logout() {
        openDropdown();
        logout_button.click();
    }
}
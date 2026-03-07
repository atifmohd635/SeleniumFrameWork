package Pages.TTABank;

import Utils.PropertiesReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUp {

    WebDriver driver;

    public SignUp(WebDriver driver){
        this.driver=driver;
    }

    //Locators

    private By FullName= By.xpath("//input[@placeholder= 'John Doe']");
    private By EmailAddress= By.xpath("//input[@placeholder= 'you@example.com']");
    private By Password= By.xpath("//input[@type= 'password']");

    public By getCreateAccountBtn() {
        return CreateAccountBtn;
    }

    private By CreateAccountBtn= By.xpath("//button[text()='Create Account']");

    //Actions
    public void signUPMethod(String name, String email, String Pass){
        driver.findElement(FullName).sendKeys(name);
        driver.findElement(EmailAddress).sendKeys(email);
        driver.findElement(Password).sendKeys(Pass);
        driver.findElement(CreateAccountBtn).click();
    }
    public String getElement(){
        return driver.findElement(CreateAccountBtn).getText();
    }
}

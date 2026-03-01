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
    private By CreateAccountBtn= By.xpath("//button[text()='Create Account']");

    //Actions
    public void signUP(String name, String email, String Pass){
        driver.get(PropertiesReader.raedKey("TTAURL"));
    }
    public String getElement(){
        return driver.findElement(CreateAccountBtn).getText();
    }
}

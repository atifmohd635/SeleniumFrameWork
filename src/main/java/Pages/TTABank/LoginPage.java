package Pages.TTABank;

import Utils.PropertiesReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    //Locators


    private By SignUpLink= By.xpath("//button[text()='Sign Up']");

    //Actions
    public void ClickSignUP(){
        driver.get(PropertiesReader.raedKey("TTAURL"));
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.findElement(SignUpLink).click();
    }

}

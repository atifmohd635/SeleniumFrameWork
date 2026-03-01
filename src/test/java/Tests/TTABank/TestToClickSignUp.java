package Tests.TTABank;

import Pages.TTABank.LoginPage;
import Pages.TTABank.SignUp;
import Utils.PropertiesReader;
import Utils.WaitHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestToClickSignUp {
    @Test
    public void VerifyClickSignUp(){
        System.setProperty("webdriver.gecko.driver",
                "D:\\PromodDutta\\SeleniumLearnATB14X\\geckodriver.exe");
        WebDriver driver=new FirefoxDriver();
        LoginPage loginPage=new LoginPage(driver);
        loginPage.signUP();
        WaitHelper.waitImplicitWait(driver,2000);
        SignUp signUp= new SignUp(driver);
        String getText=signUp.getElement();
        Assert.assertEquals(getText, PropertiesReader.raedKey("CreateAccountBtnText"));
    }
}

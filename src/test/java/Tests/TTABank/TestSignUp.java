package Tests.TTABank;

import Base.CommonToAllTest;
import Driver.DriverManager;
import Listeners.RetryAnalyzer;
import Listeners.ScreenshotListener;
import Pages.TTABank.Dashboard;
import Pages.TTABank.LoginPage;
import Pages.TTABank.SignUp;
import Utils.PropertiesReader;
import Utils.WaitHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ScreenshotListener.class)
@Test(retryAnalyzer = RetryAnalyzer.class)

public class TestSignUp extends CommonToAllTest {
    private static final Logger logger = LogManager.getLogger(TestSignUp.class);
    @Owner("Atif")
    @Description("Verify that user is able to create and then Login")
    @Test()
    public void VerifyCreateAccountAndSignIn(){
        logger.info("Starting the Testcases 'VerifyCreateAccountAndSignIn'");
        LoginPage loginPage=new LoginPage(DriverManager.getDriver());
        loginPage.ClickSignUP();
        WaitHelper.waitImplicitWait(DriverManager.getDriver(),2000);
        SignUp signUp= new SignUp(DriverManager.getDriver());
        Assert.assertTrue(DriverManager.getDriver().findElement(signUp.getCreateAccountBtn()).isDisplayed());
        signUp.signUPMethod(PropertiesReader.raedKey("userName"), PropertiesReader.raedKey("email"), PropertiesReader.raedKey("password"));
        Dashboard dashboard=new Dashboard(DriverManager.getDriver());
        dashboard.getDashboardHeading();
        Assert.assertTrue(DriverManager.getDriver().findElement(dashboard.getDashboardHeading()).isDisplayed());
        logger.info("End of the Testcases 'VerifyCreateAccountAndSignIn'");

    }
}

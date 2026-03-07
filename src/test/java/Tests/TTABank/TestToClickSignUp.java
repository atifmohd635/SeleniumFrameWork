package Tests.TTABank;

import Base.CommonToAllTest;
import Driver.DriverManager;
import Pages.TTABank.LoginPage;
import Pages.TTABank.SignUp;
import Utils.PropertiesReader;
import Utils.WaitHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestToClickSignUp extends CommonToAllTest {

    private static final Logger logger = LogManager.getLogger(TestToClickSignUp.class);
    @Owner("Atif")
    @Description("Verify that user is able to click SignUp link")
    @Test(priority = 1)
    public void VerifyClickSignUp(){
        logger.info("Starting the Testcases 'VerifyClickSignUp'");
        LoginPage loginPage=new LoginPage(DriverManager.getDriver());
        loginPage.ClickSignUP();
        WaitHelper.waitImplicitWait(DriverManager.getDriver(),2000);
        SignUp signUp= new SignUp(DriverManager.getDriver());
        String getText=signUp.getElement();
        Assert.assertEquals(getText, PropertiesReader.raedKey("CreateAccountBtnText"));
        logger.info("End of the Testcases 'VerifyClickSignUp'");
    }

}

package Tests.TTABank;

import Base.CommonToAllTest;
import Driver.DriverManager;
import Listeners.ScreenshotListener;
import Listeners.RetryAnalyzer;
import Pages.TTABank.Dashboard;
import Pages.TTABank.LoginPage;
import Pages.TTABank.SignUp;
import Pages.TTABank.TransferFundPage;
import Utils.PropertiesReader;
import Utils.WaitHelper;
import io.qameta.allure.Description;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.checkerframework.checker.units.qual.A;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ScreenshotListener.class)
@Test(retryAnalyzer = RetryAnalyzer.class)

public class AddBeneficiary extends CommonToAllTest {

    private static final Logger logger = LogManager.getLogger(AddBeneficiary.class);
    @Description("Verify that user is able to add the Beneficiary to transfer the fund")
    @Test
    public void AddBeneficiaryTest(){
        logger.info("Starting the test case AddBeneficiaryTest");
        LoginPage loginPage=new LoginPage(DriverManager.getDriver());
        loginPage.ClickSignUP();
        WaitHelper.waitImplicitWait(DriverManager.getDriver(),2000);
        SignUp signUp=new SignUp(DriverManager.getDriver());
        Assert.assertTrue(DriverManager.getDriver().findElement(signUp.getCreateAccountBtn()).isDisplayed());
        signUp.signUPMethod(PropertiesReader.raedKey("userName"), PropertiesReader.raedKey("email"), PropertiesReader.raedKey("password"));
        Dashboard dashboard=new Dashboard(DriverManager.getDriver());
        dashboard.getDashboardHeading();
        Assert.assertTrue(DriverManager.getDriver().findElement(dashboard.getDashboardHeading()).isDisplayed());
        WaitHelper.waitImplicitWait(DriverManager.getDriver(),2000);
        TransferFundPage addBeneficiary =new TransferFundPage(DriverManager.getDriver());
        addBeneficiary.ActionOnTransferFund();
        WaitHelper.waitImplicitWait(DriverManager.getDriver(),2000);
    }
}

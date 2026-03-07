package Pages.TTABank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferFundPage {
    WebDriver driver;
    public TransferFundPage(WebDriver driver) {
        this.driver = driver;
    }


    // Locators
    private By TransferFunds= By.xpath("//button[text()='Transfer Funds']");
    public void ActionOnTransferFund(){
        driver.findElement(TransferFunds).click();
    }


}

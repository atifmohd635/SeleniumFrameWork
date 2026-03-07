package Pages.TTABank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard {
    WebDriver driver;

    public By getDashboardHeading() {
        return dashboardHeading;
    }

    private By dashboardHeading= By.xpath("//h1[text()='Dashboard']");
    public Dashboard(WebDriver driver){
        this.driver=driver;
    }


}

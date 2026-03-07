package Driver;

import Utils.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class DriverManager {
    public static WebDriver getDriver() {
        return driver;
    }

    public static void setDriver(WebDriver driver) {
        DriverManager.driver = driver;
    }

    public static WebDriver driver;

    public static void init(){
        String browser= PropertiesReader.raedKey("browser");
        browser=browser.toLowerCase();

        switch (browser){
            case "firefox":
                System.setProperty("webdriver.gecko.driver",
                        "D:\\PromodDutta\\SeleniumLearnATB14X\\geckodriver.exe");
                 driver=new FirefoxDriver();
                break;

            default:
                System.out.println("Browser not started!");

        }

    }
    public static void down(){
        if(getDriver()!=null){
            driver.quit();
            driver=null;
        }

    }

}

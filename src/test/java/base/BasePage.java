package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.DriverFactory;
import utils.configReader;

public class BasePage {
    @BeforeMethod
    @Parameters("browser")
    public void setup(@Optional("chrome")String browser){
        DriverFactory.initDriver(browser);
        DriverFactory.getDriver().get(configReader.get("url"));
    }
    @AfterMethod
    public void tearDown(){
        DriverFactory.quitDriver();
    }

}

package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver initDriver(String browser){
        if(browser.equalsIgnoreCase("chrome")){
            driver.set(new ChromeDriver());
        }else{
            driver.set(new EdgeDriver());
        }
        getDriver().manage().window().maximize();

        return getDriver();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }
    public static void quitDriver(){
        getDriver().quit();
    }
}

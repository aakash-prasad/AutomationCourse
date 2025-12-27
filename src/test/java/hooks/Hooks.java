package hooks;

import config.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import setup.DriverFactory;

public class Hooks {

    private WebDriver webdriver;
    ConfigReader config = new ConfigReader();
    String browser = config.getProperty("browser");
    String url = config.getProperty("url");

    @Before
    public void setUp(){
        webdriver = DriverFactory.initBrowser(browser);
        webdriver.manage().window().maximize();
        webdriver.get(url);
    }

    @After
    public void tearDown(){
        DriverFactory.quitDriver();
    }

}

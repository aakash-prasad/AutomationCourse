package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import setup.DriverFactory;

public class Hooks {

    private WebDriver webdriver;

    @Before
    public void setUp(){
        webdriver = DriverFactory.initBrowser("chrome");
        webdriver.manage().window().maximize();
        webdriver.get("https://www.google.com/");
    }

    @After
    public void tearDown(){
        DriverFactory.quitDriver();
    }

}

package Core;

import Library_files.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void openBrowser()
    {
        Driverfactory.initialize("chrome");
    }
    @After
    public void quitDriver()
    {
        Driverfactory.driver.quit();
    }


}

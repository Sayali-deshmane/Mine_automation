package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features="C:\\Users\\admin\\IdeaProjects\\Lab_project\\src\\test\\java\\Feature\\Featurefile.feature",
        glue = {"Core","Stepdef"}
       // tags = ""
)
public class TestRunner extends AbstractTestNGCucumberTests
{
}

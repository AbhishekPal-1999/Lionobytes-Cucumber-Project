package TestNGRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "classpath:Liono360_Resources_Account_Feature/Lead_Module.feature",
    glue = {"Liono360_Lead_Stepdefination", "Liono360_Hooks"},  
    tags = "@Create_Lead or @Edit_Lead or @View_Lead",
    monochrome = true,
    dryRun = false
)
public class Runner extends AbstractTestNGCucumberTests {
}
package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = {
//               ".\\src\\test\\resources\\features\\login.feature",
                ".\\src\\test\\resources\\features\\Prepaid.feature",
//                ".\\src\\test\\resources\\features\\MIS.feature",
//                ".\\src\\test\\resources\\features\\Consumer.feature",
//                ".\\src\\test\\resources\\features\\Meter.feature",
//                ".\\src\\test\\resources\\features\\Commands.feature",
//                ".\\src\\test\\resources\\features\\Administrator.feature",
//                ".\\src\\test\\resources\\features\\Fota.feature",
//                ".\\src\\test\\resources\\features\\HES.feature"
        },
        glue = {"org.AGCL.stepDefs"},
        dryRun = false,
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json",
                "rerun:target/failed_scenarios.txt"
        },
        monochrome = true,
        publish = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

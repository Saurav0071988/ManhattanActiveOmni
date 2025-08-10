package cucumber.com.jcrew.testrunners;
import com.cucumber.listener.Reporter;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import java.io.File;



/**
 * Created by Saurav on 11-27-2019.
 */


@RunWith(Cucumber.class)
@CucumberOptions(tags = {"@OrderMAOcancellation"},
        monochrome = true, 
        plugin = {"html:target/cucumber-reports"},
        features = "features", 
        glue = {"classpath:cucumber.com.jcrew.stepdefs"})


public class MAO_OrderCancellation {

}

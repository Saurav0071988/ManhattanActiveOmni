package cucumber.com.jcrew.testrunners;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.cucumber.listener.ExtentProperties;
import com.cucumber.listener.Reporter;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

/**
 * Created by Saurav on 11-25-2019.
 */


@RunWith(Cucumber.class)
@CucumberOptions(tags = {"@InvMAOfulfillment"},
        monochrome = true, 
        plugin = {"html:target/cucumber-reports","junit:target/cucumber-reports/Cucumber.xml",
        		"com.cucumber.listener.ExtentCucumberFormatter:"}, 
        features = "features", 
        glue = {"classpath:cucumber.com.jcrew.stepdefs"})


public class MAO_OrderFulfillment {
	
	@BeforeClass
    public static void setup() {
        ExtentProperties extentProperties = ExtentProperties.INSTANCE;
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy_HH-mm-ss");
        String time = sdf.format(cal.getTime());
        String path = System.getProperty("user.dir") + File.separator + "Reports" + File.separator + "MAO_" + time;
        System.out.println(path);
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        extentProperties.setReportPath(path + "/report.html");
    }

    @AfterClass
    public static void teardown() {
        Reporter.loadXMLConfig(new File("src/test/resources/reports-config.xml"));
        Reporter.setSystemInfo("user", System.getProperty("user.name"));
    }
}

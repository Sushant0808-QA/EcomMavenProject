package testBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass2 {
	
	public	WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass (alwaysRun = true , groups= {"sanity", "master", "Regression"})
	@Parameters({"os","Browser"})
	public void setup(String os , String br) throws IOException
	{
		logger = LogManager.getLogger(this.getClass());// log4j sathi
		
		 switch(br)
		{
		case "chrome": ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);

        break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("browser not found"); return;
		}
		FileReader file = new FileReader(
			    ".\\src\\test\\resources\\alldata.properties"
			);
		p = new Properties();
		p.load(file);


		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		driver.get("https://tutorialsninja.com/demo/");
	}
	
	@AfterClass (groups= {"sanity", "master", "Regression"})
	void teardonw()
	{
		driver.quit();
	}
	
	public String captureScreenshot(String tname) throws IOException {

	    TakesScreenshot ts = (TakesScreenshot) driver;

	    File source = ts.getScreenshotAs(OutputType.FILE);

	    String targetFilePath = System.getProperty("user.dir")
	            + "\\screenshots\\" + tname + ".png";

	    File target = new File(targetFilePath);

	    target.getParentFile().mkdirs();

	    FileUtils.copyFile(source, target);

	    return target.getAbsolutePath();
	}

}

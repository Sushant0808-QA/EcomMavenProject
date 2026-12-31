package testBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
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

public class BaseClass {
	
public WebDriver driver;
public Logger logger; //log4j
public Properties p;
	
	@BeforeClass (groups = {"Regression","master", "smoke"})
	@Parameters("Browser")
	public void setup(String br) throws IOException
	
	{
		logger = LogManager.getLogger(this.getClass());// log4j sathi
		
		//loading config.properties file 
		FileReader file = new FileReader ("./src//test//resources//alldata.properties");
		p = new Properties();
		p.load(file);

		switch(br.toLowerCase())
		{
		case "chrome" : ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);

        break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("browser not matching"); return;
		
		}
		
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
			
		
	}
	
	@AfterClass (groups = {"Regression","master", "smoke"})
	public void teardown()
	{
		driver.quit();
	}
	
	public String RandomString()
	{
		String generateString = RandomStringUtils.randomAlphabetic(6);
		return generateString;
	}
	
	public String randomNum()
	{
		String generateNum = RandomStringUtils.randomNumeric(5);
		return generateNum;
	}
	
	public String For_email()
	{
		String genname = RandomStringUtils.randomAlphabetic(4);
		String genNum = RandomStringUtils.randomNumeric(2);
		return (genname + genNum + "@gmail.com");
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

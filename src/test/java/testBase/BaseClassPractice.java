package testBase;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClassPractice {
	
	public	WebDriver driver;
	public Properties p;

	
	
	@BeforeClass
	
	public void setup() throws IOException 
	{
		
		
		driver = new ChromeDriver();
		FileReader file = new FileReader(
			    ".\\src\\test\\resources\\alldata.properties"
			);
		p = new Properties();
		p.load(file);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		driver.get("https://tutorialsninja.com/demo/");
	}

}

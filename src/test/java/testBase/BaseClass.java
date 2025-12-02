package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class BaseClass {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@Parameters({"browser"})
	@BeforeClass(groups= {"sanity","regression","master"})
	public void setUp(String br) 
	{
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
		case "chrome":driver=new ChromeDriver();break;
		case "edge":driver=new EdgeDriver();break;
		default : System.out.println("Invalid Browser.........!");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	    driver.get("https://tutorialsninja.com/demo/");
    }
	
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown()
	{
       driver.quit();
	}
	
	public String randomString()
	{
		String generateString = RandomStringUtils.randomAlphabetic(5);
		return generateString;
	}
	
	public String randomNumber()
	{
		String generateNumber = RandomStringUtils.randomNumeric(10);
		return generateNumber;
	}
	
	public String randomAlpaNumeric()
	{
		String generateString = RandomStringUtils.randomAlphabetic(5);
		String generateNumber = RandomStringUtils.randomNumeric(10);
		return (generateString+"@"+generateNumber);
	}
	
	public String captureScreenShot(String tname)
	{
		String timeStamp= new SimpleDateFormat("YYYY.MM.DD.HH.mm.ss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File scourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenShot\\"+tname+"_"+timeStamp+".png";
		File targetFile=new File(targetFilePath);
		
		scourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}

}

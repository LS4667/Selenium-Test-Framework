package com.orangeHRM.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.orangeHRM.ExcelUtils.ExcelUtility;
import com.orangeHRM.actionsdriver.ActionDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


public class BaseClass {
	
	protected static Properties prop = new Properties();
	protected static ThreadLocal<WebDriver> webDriverThreadLocal = new ThreadLocal<>();
	protected static ThreadLocal<ActionDriver>actionDriverThreadLocal = new ThreadLocal<>();
    private static final Logger log = LogManager.getLogger((BaseClass.class));

	public WebDriver getdriver(){
		log.info("WebDriver instance is created for Thread local"+Thread.currentThread().getId());
		return webDriverThreadLocal.get();

    }
	public ActionDriver getActionDriver(){
		log.info("Action Driver instance is created for thread local"+Thread.currentThread().getId());
		return actionDriverThreadLocal.get();
	}

	//here we are taking property file using file path
	@BeforeSuite
	public void loadConfig() throws IOException{
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		log.info("Propertye file is initialized in Base class");
	}


	protected ExcelUtility getExcel(String sheetname) throws IOException {
		String path = prop.getProperty("ExcelPath");
		return new ExcelUtility(path,sheetname);
	}

	//here we launch the browser inheriting lauchbrowser methods and mximisign and sending app url by inheriting the configbrowser methdos
	@BeforeMethod
	public void setup(){
		System.out.println("Browser is setup");
		launchBrowser();
		log.info("Browser is lauch");
		System.out.println("Browser is configured");
		configBrowser();
		log.info("Browser is configured");
	}

	//here we are assigning the browser to driver like chrome, firefox, edge
	private void launchBrowser(){
		String browser = prop.getProperty("browser");

		switch (browser.toLowerCase()){
			case "chrome" : {
				WebDriverManager.chromedriver().setup();
				webDriverThreadLocal.set(new ChromeDriver());
				log.info("Chrome driver instance is created");
				break;
			}
			case "firefox" : {
				WebDriverManager.firefoxdriver().setup();
				webDriverThreadLocal.set(new FirefoxDriver());
				log.info("Firefox driver instance is created");
				break;
			}
			case "edge" : {
				WebDriverManager.edgedriver().setup();
				webDriverThreadLocal.set(new EdgeDriver());
				log.info("Edge driver instance is created");
				break;
			}
			default:
				log.info("Invalid browser found");
				throw new IllegalArgumentException("Invalid browser: " + browser);

		}
	}

	//here we configured the browser with maximiging and sending url in the browser
	private void configBrowser(){
		getdriver().manage().window().maximize();
		getdriver().get(prop.getProperty("applicationURL"));
		log.info("Application URL is Launched");
	}

	
	

	//tear down browser
//	@AfterMethod(alwaysRun = true)
	public void tearDown(){
		if(getdriver() != null){
			getdriver().quit();
			log.info("Driver is quite");
			webDriverThreadLocal.remove();
			log.info("Webdriver Thread is remove");
			actionDriverThreadLocal.remove();
			log.info("ActionDriver Thread is remove");
		}
	}
}









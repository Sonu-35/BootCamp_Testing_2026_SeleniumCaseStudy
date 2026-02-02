package com.coforge.CaseStudySelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class SeleniumCaseStudyForWebDrivers {
	WebDriver driver;
	String ChromeURL = "https://opensource-demo.orangehrmlive.com/";
	String EdgeURL =  "https://www.opencart.com/";
	String FirefoxURL = "https://www.bing.com/";
	String ChromeURL1 = "https://www.freecrm.com/";
	
	@Test(priority=2)
    public void ChromeTest() {
		ChromeDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver.get(ChromeURL);
		driver.manage().window().maximize();
		
		String expectedTitle = "OrangeHRM";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
		
	}
	
	@Test(priority=1)
	public void FirefoxTest() {
		FirefoxDriver driver = new FirefoxDriver();
		driver = new FirefoxDriver();
		driver.get(FirefoxURL);
		driver.manage().window().maximize();
		
		String expectedTitle = "Search - Microsoft Bing";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}
	
	@Test(priority=0)
	public void firefoxTest() {
		EdgeDriver driver = new EdgeDriver();
		driver = new EdgeDriver();
		driver.get(EdgeURL);
		driver.manage().window().maximize();
		
		String expectedTitle = "OpenCart - Open Source Shopping Cart Solution";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}
	
	@Test(priority=3)
    public void ChromeTest1() {
		ChromeDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver.get(ChromeURL1);
		driver.manage().window().maximize();
		
		String expectedTitle = "#1 Free CRM Business Software - Free Forever";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
		
	}
	
}

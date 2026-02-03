//Write a program using selenium webdriver to automate the following Test Scenarios:(LocatorsID, Name, Xpath,
// LinkText, TagName)
package com.coforge.CaseStudySelenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class caseStudy2 {
	WebDriver driver;
	int Total = 0;
	
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void testScanrios() {
		driver.get("https://www.easycalculation.com/");
		driver.findElement(By.xpath("//a[@href='//www.easycalculation.com/date-day/age-calculator.php']")).click();
		driver.findElement(By.linkText("Age Calculator")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		Total = Total + links.size();
		System.out.println("Number of Links: " + linkCount);
		
		for(int i = 1; i < 11; i++) {
			System.out.println(links.get(i).getText());
		}
		

		List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println("Number of images: " + images.size());
        for(int i = 1; i < 6; i++) {
        	WebElement img = images.get(i);
        	String src = img.getAttribute("src");
        	System.out.println("Image " + (i + 1) + " src: " + src);

		}

		driver.findElement(By.id("i21")).sendKeys("10");
		driver.findElement(By.id("i22")).sendKeys("10");
		driver.findElement(By.id("i23")).sendKeys("2003");
		driver.findElement(By.xpath("//input[@name='but']")).click();

		WebElement yourAge = driver.findElement(By.id("r1"));
		String ageText = yourAge.getAttribute("value");
		System.out.println("Your age is: " + ageText);
		
		WebElement yourAgeinDays = driver.findElement(By.id("r4"));
		String ageinDaysText = yourAgeinDays.getAttribute("value");
		System.out.println("Your age is in Days: " + ageinDaysText);
		
		WebElement yourAgeinHours = driver.findElement(By.id("r3"));
		String ageinHoursText = yourAgeinHours.getAttribute("value");
		System.out.println("Your age is in Hours: " + ageinHoursText);
		
		WebElement yourAgeinMinutes = driver.findElement(By.id("r2"));
		String ageinMinutesText = yourAgeinMinutes.getAttribute("value");
		System.out.println("Your age is in Minutes: " + ageinMinutesText);

		driver.findElement(By.xpath("//input[@value='Reset']")).click();
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}
}

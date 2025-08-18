package com.work2win.selenium;


import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class SeleniumVersionTest {

	
	 private WebDriver driver;

	   @BeforeEach
	    public void setup() {
	        WebDriverManager.chromedriver().setup(); // WebDriverManager handles the ChromeDriver setup
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }
		@Test
	    public void SampleGoogleTest() {	    
	    	 
	        driver.get("https://www.google.com/");
	         System.out.println("web driver"+System.getProperty("webdriver.chrome.driver"));
	         assertTrue(driver.getTitle().contains("Google"), "Page title does not contain 'Google'");
	         System.out.println("Successfully opened Google using WebDriverManager. with webdriver");
	         
	         // Introduce a fixed delay of 10 seconds
	         try {
	             Thread.sleep(5 * 1000); // 1000 milliseconds = 1 second
	             System.out.println("Waited for 10 seconds.");
	         } catch (InterruptedException e) {
	             e.printStackTrace();
	             Thread.currentThread().interrupt(); // Restore the interrupted status
	         }
	    }
		
	    @AfterEach
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	    }
	    	
	    
	



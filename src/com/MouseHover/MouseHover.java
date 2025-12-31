package com.MouseHover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import utility.Helper;
import library.Reusability;

public class MouseHover {
	
	public WebDriver driver;
    @Test
	public void mouse() throws Exception {
		
    driver = Helper.startBrowser("Edge");
    driver.get("https://www.easemytrip.com/");
    Reusability.ssCaptured(driver,"Launch Application");
    
    Actions action = new Actions(driver);
    action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).build().perform();
    
    Thread.sleep(5000);
	driver.findElement(By.xpath("//span[normalize-space()='Login & check bookings']")).click();
	Reusability.ssCaptured(driver,"Login Page");
	driver.quit();
		
	}

}
package com.anudip.SeleniumLabsAssignments.Day8Labs;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
		
		String parentWindowId = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[normalize-space()='Click Here']")).click();
		
		Set<String> allWindows = driver.getWindowHandles();
		
		String childWindowId=null;
		
		for(String window : allWindows) {
			if(!window.equals(parentWindowId)) {
				childWindowId = window;
				driver.switchTo().window(window);
			}
		}
		
		String childTitle = driver.getTitle();
		System.out.println("Child Title: "+childTitle);
		
		driver.switchTo().window(parentWindowId);
		String parentWindowTitle = driver.getTitle();
		
		System.out.println("Parent Window Title: "+parentWindowTitle);
		
		driver.quit();
	}
}

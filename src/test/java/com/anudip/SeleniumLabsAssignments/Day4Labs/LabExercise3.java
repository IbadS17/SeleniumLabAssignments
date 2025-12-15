package com.anudip.SeleniumLabsAssignments.Day4Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.navigate().to("https://auth.wikimedia.org/enwiki/wiki/Special:UserLogin");
		
//		CSS Selector ^ Starts with
		WebElement usernameInput = driver.findElement(By.cssSelector("input[id^='wpName']"));
		usernameInput.sendKeys("IbaadSk");
		
//		CSS Selector * Contains
		WebElement passwordInput = driver.findElement(By.cssSelector("input[id*='wpPassword']"));
		passwordInput.sendKeys("@Ap874658");
		
//		CSS Selector $ Ends With
		WebElement loginBtn = driver.findElement(By.cssSelector("button[id$='Attempt']"));
		loginBtn.click();
		
		String currentUrl = driver.getCurrentUrl();
		
		if (currentUrl.contains("title=Special:UserLogin")) {
			System.out.println("Login Failed");
		}else {
			System.out.println("Login Successfull");
		}
	}

}

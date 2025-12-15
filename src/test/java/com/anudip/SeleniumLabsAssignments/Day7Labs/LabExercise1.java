package com.anudip.SeleniumLabsAssignments.Day7Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		String isSuccess = driver.findElement(By.xpath("//h1[@class='post-title']")).getText();
		
		if (isSuccess.contains("Logged In Successfully")) {
			System.out.println("Logged In Successfully");
		} else {
			System.out.println("Login Failed!");
		}
	}

}

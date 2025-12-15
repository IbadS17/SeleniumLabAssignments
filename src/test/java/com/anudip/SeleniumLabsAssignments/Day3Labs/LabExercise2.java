package com.anudip.SeleniumLabsAssignments.Day3Labs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://practicetestautomation.com/practice-test-login/");

		driver1.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
		driver1.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");

		driver1.findElement(By.xpath("//button[@id='submit']")).click();

		WebElement successMessage = driver1.findElement(By.tagName("h1"));

		if (successMessage.getText().contains("Logged In Successfully")) {
			System.out.println("Login Test Passed!");
		} else {
			System.out.println("Login Test Failed!");
		}
	}

}

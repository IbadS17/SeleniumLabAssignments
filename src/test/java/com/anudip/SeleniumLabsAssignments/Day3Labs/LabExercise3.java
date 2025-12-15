package com.anudip.SeleniumLabsAssignments.Day3Labs;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://practicetestautomation.com/practice-test-login/");

		driver1.findElement(By.cssSelector("#username")).sendKeys("student");
		driver1.findElement(By.cssSelector("input[name='password']")).sendKeys("Password123");

		driver1.findElement(By.cssSelector(".btn")).click();
	}
}

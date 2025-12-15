package com.anudip.SeleniumLabsAssignments.Day2Labs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LabExercise2 {
	public static void main(String[] args) {

//		WebDriver driver1 = new EdgeDriver();
		EdgeDriver driver1 = new EdgeDriver();
		driver1.get("https://www.google.com/");
		WebElement searchBar = driver1.findElement(By.xpath("//textarea[@id='APjFqb']"));

		searchBar.sendKeys("Selenium WebDriver");
		String currentUrl = driver1.getCurrentUrl();
		System.out.println("Current URL: " + currentUrl);
		driver1.close();
	}

}

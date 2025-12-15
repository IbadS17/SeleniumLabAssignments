package com.anudip.SeleniumLabsAssignments.Day7Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search for products, brands and more']")));
		searchBar.sendKeys("Shoes");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul//li[@class='desktop-suggestion null']")));
		
		System.out.println("Search Suggestions are visible!");
		
		driver.quit();
		
	}

}

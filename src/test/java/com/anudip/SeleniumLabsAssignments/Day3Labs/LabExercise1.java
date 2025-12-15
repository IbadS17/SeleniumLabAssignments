package com.anudip.SeleniumLabsAssignments.Day3Labs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://www.google.com/");
		
		WebElement searchBar = driver1.findElement(By.name("q"));
		searchBar.sendKeys("Selenium WebDriver");
		Thread.sleep(1000);
		driver1.findElement(By.name("btnK")).click();
		driver1.findElements(By.cssSelector("h3")).stream().map(WebElement::getText).forEach(System.out::println);
		
//		driver1.close();

	}

}

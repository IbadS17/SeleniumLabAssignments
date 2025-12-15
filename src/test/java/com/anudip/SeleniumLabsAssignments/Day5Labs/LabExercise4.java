package com.anudip.SeleniumLabsAssignments.Day5Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LabExercise4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
//		JavascriptExecutor js = (JavascriptExecutor)driver1;
		
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver1.get("https://www.selenium.dev/selenium/web/web-form.html");
		
		WebElement dropdownElement = driver1.findElement(By.xpath("//select[@name='my-select']"));
		
		Select dropdown = new Select(dropdownElement);
//		Select by Index
		dropdown.selectByIndex(2);
		System.out.println("Selected By Index: "+dropdown.getFirstSelectedOption().getText());
		Thread.sleep(500);
		
//		Select by Value
		dropdown.selectByValue("2");
		System.out.println("Selected By Value: "+dropdown.getFirstSelectedOption().getText());
		Thread.sleep(500);
		
//		Select by Visible Text
		dropdown.selectByVisibleText("Two");
		System.out.println("Selected By Visible Text: "+dropdown.getFirstSelectedOption().getText());
		Thread.sleep(500);
		
		driver1.close();
	}

}

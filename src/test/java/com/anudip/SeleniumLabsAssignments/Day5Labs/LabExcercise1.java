package com.anudip.SeleniumLabsAssignments.Day5Labs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExcercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//ul[@role='listbox']//li//div[@role='option']//span
		
		driver1.get("https://www.google.com/");
		
		driver1.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("java thread");
		
		List<WebElement> suggestions = driver1.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']//span"));
		
		for (WebElement s : suggestions) {
			if (s.getText().equalsIgnoreCase("java thread life cycle")) {
				s.click();
				break;
			}
		}
	}
}
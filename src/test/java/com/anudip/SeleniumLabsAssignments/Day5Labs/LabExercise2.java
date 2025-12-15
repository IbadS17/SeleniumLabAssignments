package com.anudip.SeleniumLabsAssignments.Day5Labs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver1.get("https://the-internet.herokuapp.com/checkboxes");
		
		List<WebElement> checkboxes = driver1.findElements(By.cssSelector("input[type='checkbox']"));
		
		int total = checkboxes.size();
		int alreadyChecked = 0;
		int newlyChecked = 0;
		
		for (WebElement c : checkboxes) {
			if (c.isSelected()) {
				alreadyChecked++;
			}else {
				c.click();
				newlyChecked++;
			}
		}
		
		System.out.println("Total checkboxes: "+total);
		System.out.println("Already Checked Checkboxes: "+ alreadyChecked);
		System.out.println("Newly Checked Checkboxes: "+ newlyChecked);
		
	}

}

package com.anudip.SeleniumLabsAssignments.Day4Labs;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
		Thread.sleep(2000);
				
		driver1.get("https://www.bing.com/");
		Thread.sleep(2000);
				
		driver1.navigate().to("https://www.wikipedia.org/");
		Thread.sleep(2000);
				
		driver1.navigate().back();
		Thread.sleep(2000);
				
		driver1.navigate().forward();
		Thread.sleep(2000);
				
		driver1.navigate().refresh();
		Thread.sleep(2000);
				
		Dimension dimension = new Dimension(800, 600);
		driver1.manage().window().setSize(dimension);
		Thread.sleep(2000);
				
		driver1.quit();

	}
}

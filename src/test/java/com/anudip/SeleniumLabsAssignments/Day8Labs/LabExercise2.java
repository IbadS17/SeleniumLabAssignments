package com.anudip.SeleniumLabsAssignments.Day8Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Open DemoQA Frames Page
        driver.get("https://demoqa.com/frames");

        // 2. Switch to iFrame "frame2"
        driver.switchTo().frame("frame2");

        // 3. Extract text inside <h1 id="sampleHeading">
        WebElement heading = driver.findElement(By.id("sampleHeading"));
        String textInsideFrame = heading.getText();

        // 4. Print extracted text
        System.out.println("Text inside frame2: " + textInsideFrame);

        // 5. Switch back to main page
        driver.switchTo().defaultContent();

        // 6. Print confirmation
        System.out.println("Successfully extracted text from frame2!");

        driver.quit();

	}

}

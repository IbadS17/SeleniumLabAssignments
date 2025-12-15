package com.anudip.SeleniumLabsAssignments.Day9Labs;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Navigate to website
        driver.get("https://cosmocode.io/automation-practice-webtable/");

        // JavaScriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 2. Scroll down by 500 pixels
        js.executeScript("window.scrollBy(0, 500);");
        Thread.sleep(2000);

        // 3. Scroll to bottom of page
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        // 4. Scroll back to the top
        js.executeScript("window.scrollTo(0, 0);");

        driver.quit();

	}

}

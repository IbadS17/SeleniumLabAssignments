package com.anudip.SeleniumLabsAssignments.Day10Labs;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class LabExercise1 {

    public static void main(String[] args) throws IOException {

        // 1. Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 2. Open Website
        driver.get("https://www.wikipedia.org");

        // 3. Take Screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // 4. Save Screenshot to Location
        File destination = new File("D://screenshot.png");
        FileHandler.copy(source, destination);

        System.out.println("Screenshot saved at: D://screenshot.png");

        driver.quit();
    }
}

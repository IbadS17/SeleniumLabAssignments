package com.anudip.SeleniumLabsAssignments.Day10Labs;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LabExercise3 {

    public static void main(String[] args) {

        // 1. Allow insecure SSL certificates
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);

        // 2. Launch Chrome with options
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 3. Open insecure website
        driver.get("https://untrusted-root.badssl.com/");

        // 4. Retrieve title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        driver.quit();
    }
}

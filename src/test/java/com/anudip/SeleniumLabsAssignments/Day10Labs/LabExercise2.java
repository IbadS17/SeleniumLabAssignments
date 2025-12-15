package com.anudip.SeleniumLabsAssignments.Day10Labs;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Navigate to website
        driver.get("http://the-internet.herokuapp.com");

        // 2. Fetch all <a> tags
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total Links Found: " + allLinks.size());

        int brokenCount = 0;

        // 3 & 4. Extract href and check response code
        for (WebElement link : allLinks) {
            String url = link.getAttribute("href");

            // Skip null or empty links
            if (url == null || url.isEmpty()) {
                System.out.println("Skipping empty link...");
                continue;
            }

            try {
                HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                int code = connection.getResponseCode();

                if (code >= 400) {
                    System.out.println("BROKEN LINK: " + url + " --> Response Code: " + code);
                    brokenCount++;
                } else {
                    System.out.println("VALID LINK: " + url + " --> Response Code: " + code);
                }

            } catch (Exception e) {
                System.out.println("ERROR CHECKING LINK: " + url);
                brokenCount++;
            }
        }

        // 6. Print total broken links
        System.out.println("\nTotal Broken Links: " + brokenCount);

        driver.quit();
    }
}

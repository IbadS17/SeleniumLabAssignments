package com.anudip.SeleniumLabsAssignments.Day9Labs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise3 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Open website
        driver.get("https://practice.expandtesting.com/tables");

        // 2. Find ALL <a> tags on the page
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total <a> tags on the page: " + allLinks.size());


        // 3. Locate header section
        WebElement header = driver.findElement(By.tagName("header"));

        // 4. Find all <a> tags inside header
        List<WebElement> headerLinks = header.findElements(By.tagName("a"));
        System.out.println("Total <a> tags inside <header>: " + headerLinks.size());


        // 5. Print text of each header link
        System.out.println("\nHeader Link Texts:");
        for (WebElement link : headerLinks) {

            String text = link.getText().trim();

            if (text.isEmpty()) {
                System.out.println("[No text] → " + link.getAttribute("href"));
            } else {
                System.out.println(text);
            }
        }

        driver.quit();
    }
}

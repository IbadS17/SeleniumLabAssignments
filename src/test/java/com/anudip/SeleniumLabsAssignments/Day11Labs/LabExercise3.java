package com.anudip.SeleniumLabsAssignments.Day11Labs;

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

        // 1. Open the webpage
        driver.get("https://practice.expandtesting.com/dynamic-pagination-table");

        while (true) {

            // 2. Extract all student names from 1st column on current page
            List<WebElement> names = driver.findElements(
                    By.xpath("//table[@id='pagination-table']/tbody/tr/td[1]")
            );

            // Print all student names
            for (WebElement name : names) {
                System.out.println(name.getText());
            }

            // 3. Find Next button
            WebElement nextBtn = driver.findElement(By.xpath("//button[text()='Next']"));

            // Check if Next button is disabled
            String isDisabled = nextBtn.getAttribute("disabled");

            if (isDisabled != null && isDisabled.equals("true")) {
                System.out.println("\nReached last page. No more pages left.");
                break;
            }

            // Click Next button to go to next page
            nextBtn.click();
        }

        driver.quit();
    }
}

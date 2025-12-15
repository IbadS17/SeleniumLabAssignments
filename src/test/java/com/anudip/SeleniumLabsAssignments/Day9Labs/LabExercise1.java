package com.anudip.SeleniumLabsAssignments.Day9Labs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Navigate to website
        driver.get("https://practice.expandtesting.com/tables");

        // 2. Locate table rows inside table1 body
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));

        double totalSum = 0.0;

        // 3. Loop through each row & extract the Due column (4th column)
        for (WebElement row : rows) {
            // Extract text from 4th <td>
            String dueText = row.findElement(By.xpath("td[4]")).getText();  // Example: "$51.00"

            // Remove $ and convert string to double
            double dueValue = Double.parseDouble(dueText.replace("$", ""));

            // Add to total sum
            totalSum += dueValue;
        }

        // 4. Print final result
        System.out.println("Total Due Amount: $" + totalSum);

        driver.quit();

	}

}

package com.anudip.SeleniumLabsAssignments.Day11Labs;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Navigate to website
        driver.get("https://qavbox.github.io/demo/webtable/");

        // 2. Locate second table (id=table02)
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table02']/tbody/tr"));

        List<String> originalNames = new ArrayList<>();

        for (WebElement row : rows) {
            String name = row.findElement(By.xpath("td[1]")).getText().trim();
            originalNames.add(name);
        }

        System.out.println("Original Names: " + originalNames);

        List<String> sortedNames = originalNames.stream()
                .sorted()
                .collect(Collectors.toList());

        // 5. Display sorted names
        System.out.println("Sorted Names: " + sortedNames);

        if (originalNames.equals(sortedNames)) {
            System.out.println("Names are sorted.");
        } else {
            System.out.println("Names are not sorted.");
        }


        List<String> tokyoEmployees = new ArrayList<>();

        for (WebElement row : rows) {
            String office = row.findElement(By.xpath("td[3]")).getText().trim();

            if (office.equalsIgnoreCase("Tokyo")) {
                String name = row.findElement(By.xpath("td[1]")).getText().trim();
                tokyoEmployees.add(name);
            }
        }

        // 8. Print Tokyo-based employees
        System.out.println("Employees in Tokyo Office: " + tokyoEmployees);

        driver.quit();
    }
}

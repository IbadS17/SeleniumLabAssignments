package com.anudip.SeleniumLabsAssignments.Day11Labs;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Navigate to the page
        driver.get("https://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html");

        // 2. Locate the table (class = tsc_table_s13)
        List<WebElement> rows = driver.findElements(
                By.xpath("//table[@class='tsc_table_s13']/tbody/tr")
        );

        List<String> structureNames = new ArrayList<>();

        for (WebElement row : rows) {
            String name = row.findElement(By.xpath("td[1]")).getText().trim();
            structureNames.add(name);
        }

        List<String> sortedNames = structureNames.stream()
                .sorted()
                .collect(Collectors.toList());

        if (structureNames.equals(sortedNames)) {
            System.out.println("Structure names are already sorted alphabetically.");
        } else {
            System.out.println("Structure names are NOT sorted alphabetically.");
        }

        System.out.println("\nAll Structure Names:");
        structureNames.forEach(System.out::println);

        List<String> uaeStructures = new ArrayList<>();

        for (WebElement row : rows) {
            String country = row.findElement(By.xpath("td[3]")).getText().trim();

            if (country.equalsIgnoreCase("UAE")) {
                String structure = row.findElement(By.xpath("td[1]")).getText().trim();
                uaeStructures.add(structure);
            }
        }

        System.out.println("\nStructures Located in UAE:");
        uaeStructures.forEach(System.out::println);

        driver.quit();
    }
}

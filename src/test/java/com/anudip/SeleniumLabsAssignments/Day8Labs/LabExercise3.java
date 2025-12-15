package com.anudip.SeleniumLabsAssignments.Day8Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LabExercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://www.flipkart.com/");
        
        try {
            WebElement closeBtn = driver.findElement(By.xpath("//span[contains(text(),'✕')]"));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup did not appear.");
        }        
        Actions actions = new Actions(driver);
        WebElement electronicsMenu = driver.findElement(By.xpath("//span[text()='Electronics']"));
        actions.moveToElement(electronicsMenu).perform();
        WebElement searchBar = driver.findElement(By.name("q"));

        actions
                .click(searchBar)
                .keyDown(Keys.SHIFT)
                .sendKeys("mobiles")
                .keyUp(Keys.SHIFT)
                .perform();

        driver.quit();

	}

}

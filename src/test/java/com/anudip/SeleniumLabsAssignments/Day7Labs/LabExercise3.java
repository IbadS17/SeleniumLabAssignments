package com.anudip.SeleniumLabsAssignments.Day7Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://aln.anudip.org/login/index.php");
		driver.manage().window().maximize();
		
//		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("wrongUser");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("wrongPassword");
		
		driver.findElement(By.xpath("//button[@id='loginbtn']")).click();
		
		Wait<WebDriver> fluentWait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(15))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		WebElement errorMsg = fluentWait.until(d -> d.findElement(By.xpath("//div[@role='alert']")));
		System.out.println(errorMsg.getText());
		
		driver.quit();
	}

}

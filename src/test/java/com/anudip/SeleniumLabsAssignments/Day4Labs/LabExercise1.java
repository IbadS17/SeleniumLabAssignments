package com.anudip.SeleniumLabsAssignments.Day4Labs;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();

		WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
		driver1.get("https://www.ilovepdf.com/word_to_pdf");

		WebElement uploadInput = driver1.findElement(By.xpath("//input[@type='file']"));
		uploadInput.sendKeys("F:\\Documents\\sample.docx");

		WebElement uploadBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='processTask']")));
		uploadBtn.click();

		WebElement downloadBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='pickfiles']")));
		downloadBtn.click();
	}
}

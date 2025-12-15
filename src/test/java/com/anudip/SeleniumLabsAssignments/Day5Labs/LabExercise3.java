package com.anudip.SeleniumLabsAssignments.Day5Labs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LabExercise3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver1 = new ChromeDriver();
		JavascriptExecutor js = (JavascriptExecutor)driver1;
		
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver1.get("https://testpages.eviltester.com/styled/alerts/alert-test.html");
		
//		Show Alert Box
		WebElement alertBox1 = driver1.findElement(By.xpath("//button[@id='alertexamples']"));
		alertBox1.click();
		Alert alert = driver1.switchTo().alert();
		String alertText = alert.getText();
		alert.accept();
		Thread.sleep(500);
		
//		Show Confirm Box
		WebElement confirmBoxBtn =  driver1.findElement(By.xpath("//button[@id='confirmexample']"));
		js.executeScript("arguments[0].scrollIntoView(true)", confirmBoxBtn);
		Thread.sleep(300);
//		System.out.println(js.executeScript("return window.pageYOffset"));
//		js.executeScript("arguments[0].click();", confirmBoxBtn);
		confirmBoxBtn.click();
		Alert alert2 = driver1.switchTo().alert();
		String alert2Text = alert2.getText();
		alert2.dismiss();
		
//		Show Prompt Box
		WebElement promptBoxBtn =  driver1.findElement(By.xpath("//button[@id='promptexample']"));
//		js.executeScript("arguments[0].scrollIntoView({block: 'center'})", promptBoxBtn);
//		System.out.println(js.executeScript("return window.pageYOffset"));
		promptBoxBtn.click();
		Alert alert3 = driver1.switchTo().alert();
		String alert3Text = alert3.getText();
		alert3.sendKeys("Selenium Test");
		alert3.accept();
		
		System.out.println("Alert Box Message: "+alertText);
		System.out.println("Confirm Box Message: "+alert2Text);
		System.out.println("Prompt Box Message: "+alert3Text);
		
		
	}

}

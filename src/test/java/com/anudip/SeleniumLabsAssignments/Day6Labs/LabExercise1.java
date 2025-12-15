package com.anudip.SeleniumLabsAssignments.Day6Labs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;


		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();

		// Login
		driver.findElement(By.id("login2")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")))
				.sendKeys("DemoUser54");
		
		driver.findElement(By.id("loginpassword")).sendKeys("demoPass");
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		Thread.sleep(2000);
		
//		Browse the Product
		
		By laptopLocator = By.linkText("Laptops");
		WebElement laptopLink = wait.until(ExpectedConditions.elementToBeClickable(laptopLocator));
		laptopLink.click();
		
		WebElement productLink = driver.findElement(By.linkText("MacBook Pro"));
		js.executeScript("arguments[0].scrollIntoView(true);", productLink);
		wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
		
//		Add the product to cart
		driver.findElement(By.xpath("//a[@class='btn btn-success btn-lg']")).click();
		wait.until(ExpectedConditions.alertIsPresent()).accept();
		driver.findElement(By.xpath("//a[@id='cartur']")).click();
		
		Thread.sleep(2000);
		
//		Validate the cart
		List<WebElement> cartItems = driver.findElements(By.xpath("//tbody"));
		int totalItem = cartItems.size();
		
		System.out.println("Total Items in Cart: "+totalItem);
		
	}
}

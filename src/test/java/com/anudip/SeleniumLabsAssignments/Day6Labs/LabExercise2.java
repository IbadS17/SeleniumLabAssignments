package com.anudip.SeleniumLabsAssignments.Day6Labs;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabExercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		1⃣ Navigate to website
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
//		Enter search term in the search bar
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".product-item")));
		List<WebElement> productNames = driver.findElements(By.xpath("//a[normalize-space()='14.1-inch Laptop']"));
		List<WebElement> productPrices = driver.findElements(By.xpath("//span[@class='price actual-price']"));
		
		for (int i = 0; i < productNames.size(); i++) {
			String name = productNames.get(i).getText();
			String price = "Price Not Available";
			
			if(i<productPrices.size()) {
				String priceText = productPrices.get(i).getText();
				if (!priceText.isEmpty()) {
					price = priceText;	
				}
			}
			
			System.out.println("Products: "+name+" | Price: "+price);
		}
		
		
//		System.out.println(productPrices.get(0).getText());
	}

}

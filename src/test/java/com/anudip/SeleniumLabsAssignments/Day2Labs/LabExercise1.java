package com.anudip.SeleniumLabsAssignments.Day2Labs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LabExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver1 = new FirefoxDriver();
		driver1.get("https://www.selenium.dev/");
		System.out.println("Title: "+driver1.getTitle());
		System.out.println("Current URl: "+driver1.getCurrentUrl());
		driver1.close();
	}

}

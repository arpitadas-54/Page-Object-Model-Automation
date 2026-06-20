package com.practice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Helper.HelperFunction;
import com.POMCaseStudy.LoginPracticeAutomation;


public class ExternalTest {
	@Test
	public void validateUser() {
		WebDriver driver = HelperFunction.Helper("chrome", "https://practicetestautomation.com/practice-test-login/");
		LoginPracticeAutomation login = PageFactory.initElements(driver, LoginPracticeAutomation.class);
		login.LoginPratice("student", "Password123");
	}

}

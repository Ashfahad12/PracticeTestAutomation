package com.cucumber.bdd.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	
	WebDriver driver;
	
	@Given("open the browser")
	public void open_the_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    
	}

	@Given("go to application page")
	public void go_to_application_page() {
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	    
	}

	@When("enter valid username")
	public void enter_valid_username() {
	    driver.findElement(By.xpath("//*[@id='username']")).sendKeys("student");
	    
	}

	@When("enter valid password")
	public void enter_valid_password() {
	    driver.findElement(By.xpath("//*[@id='password']")).sendKeys("Password123");
	    
	}

	@When("click submit button")
	public void click_submit_button() {
	    driver.findElement(By.xpath("//*[@id='submit']")).click();
	    
	}

	@Then("login should pass and logout button should be visible")
	public void login_should_pass_and_logout_button_should_be_visible() {
	    boolean Status = driver.findElement(By.xpath("//*[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']")).isDisplayed();
	    System.out.println("Log out button is visible = " + Status);
	    
	    driver.quit();
	    
	}

	@When("enter invalid username")
	public void enter_invalid_username() {
	    driver.findElement(By.xpath("//*[@id='username']")).sendKeys("wronguser");
	    
	}

	@When("enter invalid password")
	public void enter_invalid_password() {
	    driver.findElement(By.xpath("//*[@id='password']")).sendKeys("wrongpass");
	    
	}

	@Then("login should fail and invalid username or password message should be displayed")
	public void login_should_fail_and_invalid_username_or_password_message_should_be_displayed() {
	    try {
			boolean Status = driver.findElement(By.xpath("//*[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']")).isDisplayed();
			System.out.println("Log out button is visible = " + Status);
		} catch (Exception e) {
		}
	    
	    driver.quit();
	    
	}

	@When("enter null username")
	public void enter_null_username() {
	    driver.findElement(By.xpath("//*[@id='username']")).sendKeys("");
	    
	}

	@When("enter null password")
	public void enter_null_password() {
	    driver.findElement(By.xpath("//*[@id='password']")).sendKeys("");
	    
	}



}

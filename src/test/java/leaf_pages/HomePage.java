package leaf_pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait;
	
//Constructor	
	public HomePage (WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}
	
//Locators
	
	
//Action Methods	
	
	public String getHomePageTitle() {
		
		wait.until(ExpectedConditions.titleContains("My Home"));
		
		return driver.getTitle();
		
	}

}

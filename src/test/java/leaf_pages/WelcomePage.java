package leaf_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
	WebDriver driver;
	
//Constructor	
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
//Locators
	@FindBy(id="logout")
	WebElement logoutBtn;
	
	@FindBy(xpath="//a[normalize-space(text())='CRM/SFA']")
	WebElement link;
	

//Action Methods
	public boolean logoutButton() {
		return logoutBtn.isDisplayed();
	}
	
	public boolean crmsfaLink() {
		return link.isDisplayed();
	}
	
	public void clickLink() {
		link.click();
	}
	
	public boolean  verifyWelcomePage() {
		return logoutButton() && crmsfaLink();
	}

}

//loginpage

package org.ictkerala.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setUsername(String uname) {
		WebElement name=driver.findElement(By.id("user-name"));
		name.clear();
		name.sendKeys(uname);
	}
	
	public void setPassword(String passw) {
		WebElement pass=driver.findElement(By.id("password"));
		pass.clear();
		pass.sendKeys(passw);
	}
	public void setClick() {
		WebElement clickbtn=driver.findElement(By.id("login-button"));
		clickbtn.click();
	}
	public String gettext() {
		WebElement nxt=driver.findElement(By.tagName("h3"));
		String acterr=nxt.getText();
		return acterr;
	}


}

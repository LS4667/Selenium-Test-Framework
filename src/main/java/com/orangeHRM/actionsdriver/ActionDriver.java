package com.orangeHRM.actionsdriver;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class ActionDriver {
	private WebDriver driver;
	private Actions act;
	private WebDriverWait wait;

	public ActionDriver(WebDriver driver){
		this.driver = driver;
		this.act = new Actions(driver);
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}

	public void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public void type(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

//	public String getText(WebElement element) {
//
//		return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
//	}

	public void moveToElement(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		act.moveToElement(element).perform();
	}

	public void waitForPageLoad() {
		wait.until(d ->
				((JavascriptExecutor) d)
						.executeScript("return document.readyState")
						.equals("complete"));
	}

	public String getText(WebElement element){
		wait.until(ExpectedConditions.visibilityOf(element));
		return(element.getText().trim());
	}

	public void sendText(WebElement element,String string){
		element.sendKeys(string);
	}

	//	public void switchToNewWindow(String parantWindow){
	//		for(String childWindow : driver.getWindowHandles()){
	//			if(!parantWindow.equals(childWindow)){
	//				driver.switchTo().window(childWindow);
	//				return;
	//			}
	//		}
	//		throw new RuntimeException("New Window not found");


	// Switch to new window method
	public String getCurrentWindow(){
		return driver.getWindowHandle();
	}
	public void switchToNewWindow(String parentWindow){
		parentWindow = getCurrentWindow();

		for(String window : driver.getWindowHandles()){
			if(!window.equals(parentWindow)){
				driver.switchTo().window(window);
			}
		}
	}
	public void clear(WebElement element){
		element.clear();
	}
	public void isEnabled(WebElement element){
		element.isEnabled();
	}

}






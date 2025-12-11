package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.SetUp;

public class AuthenticationPage {

	private ConfigFileReader configFilereader;
	
	
	/**@FindBy**/
	@FindBy(how = How.NAME ,using = "userName")
	public static WebElement userName;
	
	@FindBy(how = How.NAME ,using = "password")
	public static WebElement passWord ;
	
	@FindBy(how = How.NAME ,using = "submit")
	public static WebElement BtnSubmit;
	
	@FindBy(how = How.TAG_NAME,using = "h3")
	public static WebElement successMsg;
	
	public AuthenticationPage() {
		PageFactory.initElements(SetUp.getDriver(), this);
		this.configFilereader = new ConfigFileReader();
		
	}
	/**Create Methods**/
	
	public void goToUrl() {
		SetUp.getDriver().get(configFilereader.getProperties("home.url"));
		
	}
	public void filluserName(String name) {
		userName.sendKeys(name);	
	}
	
	public void fillPassWord(String password) {
		passWord.sendKeys(password);	
	}
	
	public void clickBtnSubmit() {
		BtnSubmit.click();   	
	}



}























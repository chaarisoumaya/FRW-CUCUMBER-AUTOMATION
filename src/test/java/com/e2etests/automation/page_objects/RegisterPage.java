package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.SetUp;

public class RegisterPage {
	private ConfigFileReader configFilereader;
	
	/**@FindBy**/
	@FindBy(how = How.NAME ,using = "firstName")
	public static WebElement firstName;

	@FindBy(how = How.NAME ,using = "lastName")
	public static WebElement lastName;

	@FindBy(how = How.NAME ,using = "phone")
	public static WebElement phone;
	
	@FindBy(how = How.ID ,using = "userName")
	public static WebElement userName;
	
	@FindBy(how = How.NAME ,using = "address1")
	public static WebElement address1;
	
	@FindBy(how = How.NAME ,using = "city")
	public static WebElement city;
	
	@FindBy(how = How.NAME ,using = "state")
	public static WebElement state;
	
	@FindBy(how = How.NAME ,using = "postalCode")
	public static WebElement postalCode;
	
	//@FindBy(how = HOW.,using = "1009")
	//public static WebElement country;
	
	@FindBy(how = How.NAME ,using = "email")
	public static WebElement email;
	
	@FindBy(how = How.NAME ,using = "password")
	public static WebElement password;
	
	@FindBy(how = How.NAME ,using = "confirmPassword")
	public static WebElement confirmPassword;
	
	@FindBy(how = How.NAME ,using = "submit")
	public static WebElement submit;
	public RegisterPage() {
		PageFactory.initElements(SetUp.getDriver(), this);
		this.configFilereader = new ConfigFileReader();
	}

/**Create Methods**/
public void goToUrl() {
	SetUp.getDriver().get(configFilereader.getProperties("register.url"));
}
public void fillFirstName(String soumaya) {
	firstName.sendKeys(soumaya);	
}
public void fillLastName(String chaari) {
	lastName.sendKeys(chaari);	
}
public void fillphone(String phonenumber) {
	phone.sendKeys(phonenumber);	
}	
public void fillemail(String email) {
	userName.sendKeys(email);	
}	
public void filladress(String montfleury) {
	address1.sendKeys(montfleury);	
}	
public void fillcity(String tunisia) {
	city.sendKeys(tunisia);	
}
public void fillStateAndProvince(String tunis) {
	state.sendKeys(tunis);	
}	
//public void fillPostalCode(Int 1009) {
	//userName.sendKeys(1009);	
//}	
public void fillCountry(String tunis) {
	postalCode.sendKeys(tunis);		
}
	public void fillUserName(String soumaya) {
		email.sendKeys(soumaya);
	}
		public void fillpassWord(String pswd) {
			password.sendKeys(pswd);
		}
	
		public void fillConfirmpassWord(String pswd) {
			confirmPassword.sendKeys(pswd);
		}
		public void submit() {
			submit.click();   	
		}
}
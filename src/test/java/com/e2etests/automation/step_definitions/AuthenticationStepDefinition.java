package com.e2etests.automation.step_definitions;

import org.openqa.selenium.WebDriver;

import com.e2etests.automation.page_objects.AuthenticationPage;
import com.e2etests.automation.utils.SetUp;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class AuthenticationStepDefinition {

	/**1st method:private AuthenticationPage authenticationPage = new AuthenticationPage();**/
	/**2nd method**/
	private AuthenticationPage authenticationPage;
	
	public AuthenticationStepDefinition() { 
		this.authenticationPage = new AuthenticationPage();
	}

	@Given("Je me connecte sur l application Mercury")
	public void jeMeConnecteSurLApplicationMercury() {
		authenticationPage.goToUrl();

	}

	@When("je saisie le username  {string}")
	public void jeSaisieLeUsername(String name) {
		authenticationPage.filluserName(name);
	}

	@When("je saisie le password   {string}")
	public void jeSaisieLePassword(String pswrd) {
		authenticationPage.fillPassWord(pswrd);
	}

	@When("je clique sur le boutton Submit")
	public void jeCliqueSurLeBouttonSubmit() {
		authenticationPage.clickBtnSubmit();
	}

	@Then("je me rederige vers la page Home {string}")
	public void jeMeRederigeVersLaPageHome(String text) {

		String message = AuthenticationPage.successMsg.getText();
		Assert.assertEquals(text, message);
	}

}

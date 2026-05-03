package stepdefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.AddPlacePojo;
import pojo.LoginPayloadPojo;
import testdata.LoginTestData;
import testdata.TestDataBuild;
import utils.APIResources;
import utils.MySqlUtils;
import utils.ReusableMethods;


public class StepDefinitions {

	//request specification
	RequestSpecification reqSpec;
	
	LoginTestData loginPayload ;
	
	LoginPayloadPojo loginReqBody ;
	
	//json path
	JsonPath js;
	
	Response response;

@Given("Login payload with {string} {string}")
public void login_payload_with(String username, String password) {
    // Write code here that turns the phrase above into concrete actions
	reqSpec=ReusableMethods.getLoginRequestSpecification();
	loginPayload = new LoginTestData();
	loginReqBody = loginPayload.addLoginTestData(username, password);
}


@When("user calls {string} with {string} http request")
public void user_calls_with_http_request(String resourceName,String requestType) {
    // Write code here that turns the phrase above into concrete actions
	  // Convert string → enum
    APIResources resourceAPI = APIResources.valueOf(resourceName);
    
	response = RestAssured
	.given()
	.spec(reqSpec)
	.body(loginReqBody)
	.when()
	.post(resourceAPI.getResource().toString());
	js=new JsonPath(response.asString());
}


@Then("the API call got success with status code {int}")
public void the_api_call_got_success_with_status_code(int expectedResponseCode) {
    // Write code here that turns the phrase above into concrete actions
	 int actualResponseCode = response.getStatusCode();
	Assert.assertEquals("Status code mismatch", expectedResponseCode, actualResponseCode);
}

@Then("{string} is present in response body")
public void is_present_in_response_body(String key) {
    // Write code here that turns the phrase above into concrete actions
	String value = js.getString(key);
	 Assert.assertTrue(
		        "Key '" + key + "' is missing in response.\nResponse was:\n" + js.getString("errorMessage"),
		        value != null && !value.isEmpty()
		    );}

}

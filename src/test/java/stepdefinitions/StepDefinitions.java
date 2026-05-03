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
import testdata.TestDataBuild;
import utils.APIResources;
import utils.ReusableMethods;


public class StepDefinitions {

	//request specification
	RequestSpecification reqSpec;
	
	//test data
	TestDataBuild testData ;
	
	AddPlacePojo reqBody;
	
	//json path
	JsonPath js;
	
	Response response;
	

@Given("Add Place with {string}  {string} {string}")
	public void add_place_with(String name, String address, String language) {
    // Write code here that turns the phrase above into concrete actions
	reqSpec=ReusableMethods.getRequestSpecification();
	testData = new TestDataBuild();
	reqBody = testData.addPlacePayload(name, address, language);
}

@When("user calls {string} with {string} http request")
public void user_calls_with_http_request(String resourceName,String requestType) {
    // Write code here that turns the phrase above into concrete actions
	  // Convert string → enum
    APIResources resourceAPI = APIResources.valueOf(resourceName);
    
	response = RestAssured
	.given()
	.spec(reqSpec)
	.body(reqBody)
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

@Then("{string} in response body is {string}")
public void in_response_body_is(String responsekey, String responseExpectedValue) {
    // Write code here that turns the phrase above into concrete actions
	String responseActualValue=js.getString(responsekey);
	Assert.assertEquals("Status value mismatch", responseExpectedValue, responseActualValue);
}

@Then("verify place_Id created maps to {string} using {string}")
public void verify_place_id_created_maps_to_using(String responsekey, String responseExpectedValue) {
    // Write code here that turns the phrase above into concrete actions
	
	String responseActualValue=js.getString(responsekey);
	Assert.assertEquals("Status value mismatch", responseExpectedValue, responseActualValue);
}



}

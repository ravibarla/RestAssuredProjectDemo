package tests;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.AddPlacePojo;
import testdata.TestDataBuild;
import utils.ReusableMethods;

import static io.restassured.RestAssured.given;

public class DemoProject {
    public void getDemo() {
        RequestSpecification reqSpec = ReusableMethods.getRequestSpecification();
        String name = "ravi";
        String address = "chennai, Tamil Nadu";
        String language = "english";

        TestDataBuild testDataBuild = new TestDataBuild();
        AddPlacePojo reqBody = testDataBuild.addPlacePayload(name, address, language);

        Response res = given()
                .spec(reqSpec)
                .body(reqBody)
                .log().all()
                .when()
                .post("/maps/api/place/add/json")
                .then().log().all()
                .extract().response();

        System.out.println("response : " + res.asString());
    }
}

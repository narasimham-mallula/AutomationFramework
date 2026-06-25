package api.client;

import api.specifications.RequestSpecs;
import api.specifications.ResponseSpecs;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class APIClient {

    public Response executeGet (String endpoint){
        return given().
                spec(RequestSpecs.getRequestSpec()).log().all()
                .when().
                get(endpoint);
    }

    public <T> T get(String endpoint, Class<T> responseClass) {
        Response response = executeGet(endpoint);
                response.then()
                        .spec(ResponseSpecs.getResponseSpec());
                response.then().log().all();
                return response.as(responseClass);
    }

    public <T> T post(String endpoint, Object testData, Class<T> responseClass){
        Response response = given()
                .spec(RequestSpecs.getRequestSpec())
                .body(testData)
                .log().all()
                .when()
                .post(endpoint);
                response.then().log().all();
            return response.as(responseClass);
    }

    public <T> T getWithQueryParam(String endpoint,String paramName,String paramValue,Class<T> responseClass) {

        Response response =given().spec(RequestSpecs.getRequestSpec())
                        .queryParam(paramName, paramValue).when().get(endpoint);
        System.out.println("The status code is --------------"+response.statusCode());
        response.then().log().all().spec(ResponseSpecs.getResponseSpec());
        return response.as(responseClass);
    }
}

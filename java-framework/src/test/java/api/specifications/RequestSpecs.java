package api.specifications;

import api.auth.TokenManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecs {

    public static RequestSpecification getRequestSpec(){

        return new RequestSpecBuilder().
                setBaseUri("https://jsonplaceholder.typicode.com/").
                setContentType("application/json").
                addHeader("Authorization", "Bearer "+ TokenManager.getToken()).
                build();
    }
}

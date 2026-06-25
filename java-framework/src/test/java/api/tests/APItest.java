package api.tests;

import api.client.APIClient;
import api.endPoints.EndPoints;
import api.models.CreateUserRequest;
import api.models.CreateUserResponse;
import api.models.User;
import api.specifications.ResponseSpecs;
import api.validators.UserValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.JsonUtils;

import static io.restassured.RestAssured.given;

public class APItest {
    //@Test
    public void geRequestValidation() {
        APIClient client = new APIClient();
        User user = client.get(EndPoints.GET_USER, User.class);

        System.out.println(user.getUsername());
        System.out.println(user.getEmail());
        System.out.println(user.getAddress().getGeo().getLat());
        System.out.println(user.getCompany().getCatchPhrase());
    }
   // @Test
    public void postRequestValidation(){
        APIClient client = new APIClient();
        CreateUserRequest newuser =
                new CreateUserRequest("Narasimham", "QA Test Lead");
        CreateUserResponse user = client
                .post(EndPoints.CREATE_USER, newuser, CreateUserResponse.class);

        System.out.println("Id value is "+user.getId());
    }

     @Test(invocationCount = 2)
    public void postRequestValidationWithJson(){
        String filepath  = "src/test/resources/testdata/createUser.json";
        APIClient client = new APIClient();
        CreateUserRequest requestUser =
                JsonUtils.readJsonObject(filepath, CreateUserRequest.class);

        CreateUserResponse responseUser = client
                .post(EndPoints.CREATE_USER, requestUser, CreateUserResponse.class);

        System.out.println("Id value is "+responseUser.getId());
         UserValidator.validateUserCreation(requestUser,responseUser);
    }
}

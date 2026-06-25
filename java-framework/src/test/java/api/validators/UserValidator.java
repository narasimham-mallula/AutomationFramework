package api.validators;

import api.models.CreateUserRequest;
import api.models.CreateUserResponse;
import org.testng.Assert;

public class UserValidator {
    public static void validateUserCreation(CreateUserRequest userRequest, CreateUserResponse userResponse){
        Assert.assertEquals(userRequest.getName(),userResponse.getName());
        Assert.assertEquals(userRequest.getJob(),userResponse.getJob());

    }
}

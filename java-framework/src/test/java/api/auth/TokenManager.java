package api.auth;

import api.models.TokenRequest;
import api.models.TokenResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TokenManager {
    private static final String CLIENT_ID = "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com";
    private static final String CLIENT_SECRET = "erZOWM9g3UtwNRj340YYaK_W";
    private static final String TOKEN_URL =  "https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";
    private static final String GRAND_TYPE = "client_credentials";
    private static final String SCOPE = "trust";
    private static String accessToken;
    private static long tokenExpiryTime;

    public static String getToken(){
        if(accessToken != null &&
                System.currentTimeMillis() < tokenExpiryTime)
        {
            return accessToken;
        }
        System.out.println("Generating token.....................");
        TokenResponse tokenResponse = requestToken();
        accessToken = tokenResponse.getAccess_token();
        tokenExpiryTime =
                System.currentTimeMillis()
                        + (tokenResponse.getExpires_in() * 1000L);
        return  accessToken;
    }

    public static TokenResponse requestToken(){
        TokenRequest tokenRequest = new TokenRequest(CLIENT_ID, CLIENT_SECRET,"client_credentials");
        System.out.println("Grand type of the token is -> "+tokenRequest.getGrant_type());
        return executeTokenRequest(tokenRequest);
    }

    public static TokenResponse executeTokenRequest(TokenRequest tokenRequest){
        Response response = given().log().all().
                formParam("client_id", tokenRequest.getClient_id()).
                formParam("client_secret", tokenRequest.getClient_secret()).
                formParam("grant_type", GRAND_TYPE).
                formParam("scope",SCOPE).
                when().
                post(TOKEN_URL);
                response.then().log().all();
                return response.as(TokenResponse.class);    }
}

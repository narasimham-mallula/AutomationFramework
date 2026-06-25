package api.tests;

import api.BasePackage.BaseTest;
import api.auth.TokenManager;
import api.client.APIClient;
import api.endPoints.EndPoints;
import api.rahulshettymodels.Course;
import api.rahulshettymodels.CourseResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CourseLibraryPage;
import pages.RahulHomePage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Step;

@Epic("API Framework")
@Feature("API to UI Validation")
@Story("Validate courses between API and UI")
public class CourseAPITest extends BaseTest {

    @Test
    public void getRahulCourses() throws InterruptedException {

        List<String> apiCourses = getCoursesFromAPI();
        List<String> uiCourses = getCoursesFromUI();
        Collections.sort(apiCourses);
        Collections.sort(uiCourses);

        System.out.println("API Course Count : "+ apiCourses.size());

        System.out.println("UI Course Count : "+ uiCourses.size());

        System.out.println("API Courses : "+ apiCourses);

        System.out.println("UI Courses : "+ uiCourses);
        //Assert.assertEquals(apiCourses,uiCourses);
    }

    @Step("Get all course titles from UI")
    public List<String> getCoursesFromUI() {

        RahulHomePage homePage = new RahulHomePage();

        homePage.openApplication(EndPoints.Courses_Get_UI);

        Assert.assertTrue(homePage.isCoursesLinkClickable());

        CourseLibraryPage coursesPage =homePage.navigateToCoursesPage();

        Assert.assertTrue(coursesPage.isCoursesDisplayed());

        return coursesPage.getAllCourseTitles();
    }

    @Step("Get all course titles from API")
    public List<String> getCoursesFromAPI() {

        String accessToken = TokenManager.getToken();
        APIClient client = new APIClient();

        CourseResponse courseResponse =client.getWithQueryParam(
                        EndPoints.GetCourses,"access_token",accessToken,CourseResponse.class);
        List<String> apiCourses = new ArrayList<>();

        for (Course course : courseResponse.getCourses().getWebAutomation()) {
            apiCourses.add(course.getCourseTitle());
        }

        for (Course course : courseResponse.getCourses().getApi()) {
            apiCourses.add(course.getCourseTitle());
        }

        for (Course course : courseResponse.getCourses().getMobile()) {
            apiCourses.add(course.getCourseTitle());
        }
        return apiCourses;
    }

}
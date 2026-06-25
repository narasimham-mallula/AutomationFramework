package pages;

import base.BasePage;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class CourseLibraryPage extends BasePage {

    private final By courseTitle =By.cssSelector("div.flex.rounded-2xl>div>h3");

     public boolean isCoursesDisplayed(){
         return isDisplayed(courseTitle);
     }
     public List<String> getAllCourseTitles(){
         List<String> courses = new ArrayList<>();
         if(isCoursesDisplayed()){
             driver.findElements(courseTitle).forEach(e->courses.add(e.getText()));
             return courses;
         }
         return courses;
     }
}

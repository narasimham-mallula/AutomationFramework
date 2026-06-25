package pages;

import base.BasePage;
import org.openqa.selenium.By;

public class RahulHomePage extends BasePage {
        private final By courses = By.xpath("//a[contains(@href,'course-library')]");

        public void openApplication(String url) {
        driver.get(url);
        }
        public boolean isCoursesLinkClickable(){
            return waitForElementClickable(courses);
        }

        public CourseLibraryPage navigateToCoursesPage(){
                click(courses);
                return new CourseLibraryPage();
        }
}

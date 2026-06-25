package api.tests;

import io.qameta.allure.Step;
import org.testng.annotations.Test;

public class AllureTestClass {

    @Test
    public void testSteps() {
        stepOne();
        stepTwo();
    }

    @Step("Step One")
    public void stepOne() {
        System.out.println("Executing Step One");
    }

    @Step("Step Two")
    public void stepTwo() {
        System.out.println("Executing Step Two");
    }

}

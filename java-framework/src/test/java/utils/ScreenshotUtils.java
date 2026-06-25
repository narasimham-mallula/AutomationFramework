package utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtils {

    public static byte[] captureScreenshot() {

        return ((TakesScreenshot)
                DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);
    }
}
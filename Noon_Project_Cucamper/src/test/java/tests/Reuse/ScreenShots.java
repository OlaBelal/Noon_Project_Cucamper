package tests.Reuse;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenShots {
    public static File takeScreenShot(WebDriver drive,String path) throws IOException {
        TakesScreenshot takesScreenshot=(TakesScreenshot) drive;
        File screenShot= takesScreenshot.getScreenshotAs(OutputType.FILE);
        File dest=new File(path);
        FileHandler.copy(screenShot,dest);
        return dest;
    }

}

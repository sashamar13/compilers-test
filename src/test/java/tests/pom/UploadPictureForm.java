package tests.pom;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Path;
import java.sql.Driver;

public class UploadPictureForm {
    WebDriver driver = new ChromeDriver();
    @Test
    public void uploadPicture () throws InterruptedException {
        driver.get("https://demoqa.com/automation-practice-form");
        String filePath = Path.of("src/test/resources/test-image.png").toAbsolutePath().toString();
        System.out.println(filePath);
        //Thread.sleep(5000);
        WebElement upload = driver.findElement(By.id("uploadPicture"));
        upload.sendKeys(filePath);
    }
}

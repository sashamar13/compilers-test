package tests.UI;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseUiTest {
    @Test
    public void test () throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));


        //Thread.sleep(2000);
        driver.get("https://demoqa.com/automation-practice-form");
        By usernameLocator = By.xpath("//input[@id='firstName']");
        //WebElement userNameElement = driver.findElement(usernameLocator);
        WebElement userNameElement = wait.until(ExpectedConditions.elementToBeClickable(usernameLocator));
        userNameElement.sendKeys("Pavel");
        userNameElement.clear();
        By lastNameLocator = By.xpath("//*[@id='lastName']");
        WebElement lastNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameLocator));
        lastNameElement.sendKeys("Malcev");
        By maleLocator = By.xpath("//*[@id='gender-radio-1']");
//        WebElement maleElement = driver.findElement(maleLocator);
//        maleElement.click();


    }
}

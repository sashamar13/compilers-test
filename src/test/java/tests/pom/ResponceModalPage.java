package tests.pom;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ResponceModalPage {
    private final WebDriver webDriver;
    private final WebDriverWait wait;
    private final By userNameResultLocator = By.tagName("//td[normalize-space(.)='Student Name']/following-sibling::td[1]");

    public ResponceModalPage(WebDriver webDriver, WebDriverWait wait) {
        this.webDriver = webDriver;
        this.wait = wait;
    }

    public String getUsername () {
        WebElement element = webDriver.findElement(userNameResultLocator);
        return element.getText();
    }
}

package tests.pom;

import org.example.PagePracticeFormResponce;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PagePracticeForm {
    private final WebDriver webDriver;
    private final WebDriverWait wait;

    private final By usernameLocator = By.xpath("//input[@id='userName']");
    private final By emailLocator = By.xpath("//*[@id='userEmail']");
    private final By currentAddressLocator = By.xpath("//*[@id='currentAddress']");
    private final By permanentAddressLocator = By.xpath("//*[@id='permanentAddress']");
    private final By submitLocator = By.xpath("//*[@id='submit']");

    public PagePracticeForm (WebDriver driver, WebDriverWait wait) {
        this.webDriver = driver;
        this.wait = wait;
    }

    public PagePracticeForm setUsernameLocator (String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameLocator)).sendKeys(username);
        return this;
    }

    public PagePracticeForm setEmail (String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailLocator)).sendKeys(email);
        return this;
    }

    public PagePracticeForm setcurrentAddress (String currentAddress) {
        wait.until(ExpectedConditions.elementToBeClickable(currentAddressLocator)).sendKeys(currentAddress);
        return this;
    }

    public PagePracticeForm setpermanentAddress (String permanentAddress) {
        wait.until(ExpectedConditions.elementToBeClickable(permanentAddressLocator)).sendKeys(permanentAddress);
        return this;
    }

    public PagePracticeFormResponce click () {
        wait.until(ExpectedConditions.elementToBeClickable(submitLocator)).click();

        String nameText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='name']"))).getText();
        String emailText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='email']"))).getText();
        String currentAddressText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='currentAddress']"))).getText();
        String permanentAddressText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='permanentAddress']"))).getText();

        return new PagePracticeFormResponce(nameText, currentAddressText, emailText, permanentAddressText);
    }

    public PagePracticeForm open () {
        webDriver.get("https://demoqa.com/text-box");
        return this;
    }

}
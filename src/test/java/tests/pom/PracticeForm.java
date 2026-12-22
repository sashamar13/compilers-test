package tests.pom;
import org.example.PagePracticeFormResponce;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.sql.Driver;
import java.time.Duration;

public class PracticeForm {
    private final WebDriver webDriver;
    private final WebDriverWait wait;

    private final By firstNameLocator = By.xpath("//input[@id='firstName']");
    private final By lastNameLocator = By.xpath("//input[@id='lastName']");
    private final By emailLocator = By.xpath("//*[@id='userEmail']");
    private final By genderMaleLocator = By.xpath("//*[@id='gender-radio-1']");
    private final By genderFemaleLocator = By.xpath("//*[@id='gender-radio-2']");
    private final By genderOtherLocator = By.xpath("//*[@id='gender-radio-3']");
    private final By phoneNumberLocator = By.xpath("//*[@id='userNumber']");
    // private final By submitLocator = By.xpath("//*[@id='submit']");
    private final By calendarLocator = By.xpath("//*[@id='dateOfBirthInput']");
    //private final By dayLocator = By.xpath("//*[@class='react-datepicker__day react-datepicker__day']");
    private final By monthLocator = By.xpath("//*[@class='react-datepicker__month-select']");
    private final By yearLocator = By.xpath("//*[@class='react-datepicker__year-select']");
    private final By subjectContainerLocator = By.xpath("//*[@id='subjectsInput']");
    //private final By hobbiesSportsLocator = By.xpath("//*[@id='hobbies-checkbox-1']");
    //private final By hobbiesReadingLocator = By.xpath("//*[@id='hobbies-checkbox-2']");
    //private final By hobbiesMusicLocator = By.xpath("//*[@id='hobbies-checkbox-3']");
    //private final By pictureLocator = By.xpath("//*[@id='uploadPicture']");
    private final By currentAddressLocator = By.xpath("//*[@id='currentAddress']");
    private final By selectStateLocator = By.xpath("//*[@id='state']");
    private final By selectCityLocator = By.xpath("//*[@id='city']");
    private final By submitButtonLocator = By.xpath("//button[@id='submit']");


    public PracticeForm(WebDriver webDriver, WebDriverWait wait) {
        this.webDriver = webDriver;
        this.wait = wait;
    }

    public PracticeForm setFirstNameLocator(String firstName) {
        wait.until(ExpectedConditions.elementToBeClickable(firstNameLocator)).sendKeys(firstName);
        return this;
    }

    public PracticeForm setLastNameLocator(String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(lastNameLocator)).sendKeys(lastName);
        return this;
    }

    public PracticeForm setEmailLocator(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailLocator)).sendKeys(email);
        return this;
    }

    public PracticeForm setMaleLocator() {
        wait.until(ExpectedConditions.elementToBeClickable(genderMaleLocator)).click();
        return this;
    }

    public PracticeForm setFemaleLocator() {
        wait.until(ExpectedConditions.elementToBeClickable(genderFemaleLocator)).click();
        return this;
    }

    public PracticeForm setOtherLocator() {
        wait.until(ExpectedConditions.elementToBeClickable(genderOtherLocator)).click();
        return this;
    }

    public PracticeForm setPhoneNumberLocator(String phoneNumber) {
        wait.until(ExpectedConditions.elementToBeClickable(phoneNumberLocator)).sendKeys(phoneNumber);
        return this;
    }

    public PracticeForm setCalendarLocator() {
        wait.until(ExpectedConditions.elementToBeClickable(calendarLocator)).click();
        return this;
    }

    public PracticeForm setYearLocator(String year) {
        WebElement yearElement = wait.until(ExpectedConditions.visibilityOfElementLocated(yearLocator));
        new Select(yearElement).selectByVisibleText(year);
        return this;

    }

    public PracticeForm setMonthLocator(String month) {
        WebElement monthElement = wait.until(ExpectedConditions.visibilityOfElementLocated(monthLocator));
        new Select(monthElement).selectByVisibleText(month);
        return this;

    }

    public PracticeForm setDayLocator(String day) {
        By dynamicDay = By.xpath("//div[contains(@class, 'react-datepicker__day') and text()='" + day + "']");
        wait.until(ExpectedConditions.elementToBeClickable(dynamicDay)).click();
        return this;

    }

    public PracticeForm setSubjectContainerLocator(String subject) {
        wait.until(ExpectedConditions.elementToBeClickable(subjectContainerLocator)).sendKeys(subject);
        By subjectDynamicLocator = By.xpath("//div[contains(@class, 'subjects-auto-complete__option') and text()='" + subject + "']");
        wait.until(ExpectedConditions.elementToBeClickable(subjectDynamicLocator)).click();
        return this;
    }

    public PracticeForm selectHobby(String hobbyName) {
        By labelLocator = By.xpath("//label[text()='" + hobbyName + "']");
        WebElement label = wait.until(ExpectedConditions.elementToBeClickable(labelLocator));
        String checkboxId = label.getAttribute("for");
        WebElement checkbox = webDriver.findElement(By.id(checkboxId));
        if (!checkbox.isSelected()) {
            label.click();
        }
        return this;
    }

    public PracticeForm uploadImage() {
        String filePath = Path.of("src/test/resources/test-image.png").toAbsolutePath().toString();
        //System.out.println(filePath);
        WebElement upload = wait.until(ExpectedConditions.elementToBeClickable(By.id("uploadPicture")));
        upload.sendKeys(filePath);
        return this;
    }

    public PracticeForm setCurrentAddressLocator(String currentAddress) {
        wait.until(ExpectedConditions.elementToBeClickable(currentAddressLocator)).sendKeys(currentAddress);
        return this;
    }

    public PracticeForm click() {
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
        ((JavascriptExecutor) webDriver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center', inline: 'nearest'});", submit);
        submit.click();
        return this;


    }
    public PracticeForm selectState(String stateName) {
        wait.until(ExpectedConditions.elementToBeClickable(selectStateLocator)).click();
        By stateOption = By.xpath("//div[text()='" + stateName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(stateOption)).click();
        return this;
    }

    public PracticeForm selectCity(String cityName) {
        wait.until(ExpectedConditions.elementToBeClickable(selectCityLocator)).click();
        By cityOption = By.xpath("//div[text()='" + cityName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(cityOption)).click();
        return this;
    }
}

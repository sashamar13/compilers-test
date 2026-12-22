package tests.pom;
import org.example.PagePracticeFormResponce;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private PracticeForm practiceForm;
    @BeforeEach
    public void setUp () {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://demoqa.com/automation-practice-form");
        practiceForm = new PracticeForm(driver, wait);

    }
    @Test
    public void FirstTest () {
        practiceForm
                .setFirstNameLocator("Viktor")
                .setLastNameLocator("Ivanov")
                .setEmailLocator("test@mail.ru")
                .setMaleLocator()
                .setPhoneNumberLocator("9191835569")
                .setCalendarLocator()
                .setYearLocator("2001")
                .setMonthLocator("October")
                .setDayLocator("17")
                .setSubjectContainerLocator("English")
                .selectHobby("Sports")
                .uploadImage()
                .setCurrentAddressLocator("Moscow")
                .selectState("NCR")
                .selectCity("Delhi")
                .click();
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("example-modal-sizes-title-lg"))).getText();

        assertEquals("Thanks for submitting the form", title);

        PracticeFormResponse responsePage = new PracticeFormResponse(driver, wait);

        assertEquals("Viktor Ivanov", responsePage.getValueByLabel("Student Name"));
        assertEquals("test@mail.ru", responsePage.getValueByLabel("Student Email"));
        assertEquals("Male", responsePage.getValueByLabel("Gender"));
        assertEquals("9191835569", responsePage.getValueByLabel("Mobile"));
        assertEquals("17 October,2001", responsePage.getValueByLabel("Date of Birth"));
        assertEquals("English", responsePage.getValueByLabel("Subjects"));
        assertEquals("Sports", responsePage.getValueByLabel("Hobbies"));
    }
    }


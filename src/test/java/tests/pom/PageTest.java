package tests.pom;

import org.example.PagePracticeFormResponce;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageTest {
    public PagePracticeForm pagePracticeForm;
    WebDriver webDriver;
    WebDriverWait webDriverWait;
    @BeforeEach
    public void setUp () {
        webDriver = new ChromeDriver();
        webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
        pagePracticeForm = new PagePracticeForm(webDriver, webDriverWait);

    }
    @Test
    public void myFirstTest () {
//        pagePracticeForm.open();
//        pagePracticeForm.setcurrentAddress("г.Москва");
//        pagePracticeForm.setpermanentAddress("г.Воронеж");
//        pagePracticeForm.setEmail("qw3423@mail.ru");
//        pagePracticeForm.setUsernameLocator("Vanya");
//        pagePracticeForm.click();
        PagePracticeFormResponce responce = pagePracticeForm
                .open()
                .setcurrentAddress("c.Moscow")
                .setUsernameLocator("VAnya")
                .setpermanentAddress("c.Voronezh")
                .setEmail("sdger@hjnm.ru")
                .click();
        Assertions.assertEquals(responce.currentAddress, "Current Address :c.Moscow");

    }




}

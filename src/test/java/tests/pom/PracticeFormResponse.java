package tests.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


    public class PracticeFormResponse {
        private final WebDriver driver;
        private final WebDriverWait wait;

        public PracticeFormResponse(WebDriver driver, WebDriverWait wait) {
            this.driver = driver;
            this.wait = wait;
        }

        public String getValueByLabel(String labelText) {
            By locator = By.xpath("//td[text()='" + labelText + "']/following-sibling::td");
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        }

        public void close() {
            driver.findElement(By.id("closeLargeModal")).click();
        }
    }

package KSRTC.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static KSRTC.Base.baseTests.driver;

public class passengerDetailsPage_logic extends passengerDetailsPage_Po{

    static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public static void enterPhone(String phone) {
        WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));
        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public static void enterEmail(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        emailField.clear();
        emailField.sendKeys(email);
    }

    public static void clickProceedAsGuest() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedAsGuestButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public static void enterPassengerName(String name) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(passengerNameInput));
        nameField.clear();
        nameField.sendKeys(name);
    }

    public static void selectGender(String gender) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(genderDropdown));
        dropdown.click();

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(genderOption(gender)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }

    public static void enterPassengerAge(String age) {
        WebElement ageField = wait.until(ExpectedConditions.visibilityOfElementLocated(passengerAgeInput));
        ageField.clear();
        ageField.sendKeys(age);
    }

    public static void clickProceedToCheckout() throws InterruptedException {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        Thread.sleep(2000); // Wait for navigation

    }


}

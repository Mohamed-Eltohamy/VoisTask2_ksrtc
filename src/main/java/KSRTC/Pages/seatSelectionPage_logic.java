package KSRTC.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static KSRTC.Base.baseTests.driver;

public class seatSelectionPage_logic extends seatSelectionPage_Po {

    static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public static void clickSelectSeatsButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(selectSeatsButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public static void selectSeat(String seatNumber) {
        WebElement seatElement = wait.until(ExpectedConditions.visibilityOfElementLocated(seat(seatNumber)));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", seatElement);

        wait.until(ExpectedConditions.elementToBeClickable(seatElement));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", seatElement);
    }

    public static void selectBoardingPoint() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(boardingPointDropdown));
        dropdown.click();

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(firstBoardingPointOption));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }

    public static void selectDroppingPoint() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(droppingPointDropdown));
        dropdown.click();

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(firstDroppingPointOption));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }

    public static void proceedToPassengerDetails() throws InterruptedException {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedToPassengerDetailsBtn));
        btn.click();
        Thread.sleep(2000); // Wait for navigation
    }
}

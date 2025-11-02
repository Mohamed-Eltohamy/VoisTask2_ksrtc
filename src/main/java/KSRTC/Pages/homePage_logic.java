package KSRTC.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static KSRTC.Base.baseTests.driver;

public class homePage_logic extends homePage_PO {

    static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public static void selectDepartureCity(String cityName) {

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(departureCityDropdown));
        dropdown.click();

        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchCityInput));
        searchField.clear();
        searchField.sendKeys(cityName);

        // wait for the ACTUAL clickable option (highlighted result)
        WebElement city = wait.until(ExpectedConditions
                .elementToBeClickable(cityFromList(cityName)));

        // perform real click using actions (Chosen.js reacts to mousedown)
        Actions actions = new Actions(driver);
        actions.moveToElement(city).pause(300).click().perform();

        // small wait to ensure dropdown closes
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cityFromList(cityName)));
    }

    public static void selectDestinationCity(String cityName) {

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(destinationCityDropdown));
        dropdown.click();

        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(destinationSearchInput));
        searchField.clear();
        searchField.sendKeys(cityName);

        // Wait for the interactive dropdown result
        WebElement city = wait.until(ExpectedConditions.elementToBeClickable(destinationCityFromList(cityName)));

        Actions actions = new Actions(driver);
        actions.moveToElement(city).pause(300).click().perform();

        // Ensure the dropdown closes
        wait.until(ExpectedConditions.invisibilityOfElementLocated(destinationCityFromList(cityName)));
    }

    public static void selectDate(String date) {
        String[] dateParts = date.split("-");
        String day = dateParts[0];
        String month = dateParts[1];
        String year = dateParts[2];

        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(departDateInput));
        dateInput.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(calendarMonthYear));

        while (true) {
            String displayed = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarMonthYear)).getText();

            if (displayed.contains(month) && displayed.contains(year)) {
                break;
            }
            wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
        }

        WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(dayCell(day)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dayElement);
    }

    public static void clickSearchBusesButton() {
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchBusesBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchBtn);
    }

}

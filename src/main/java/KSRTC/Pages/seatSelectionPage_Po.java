package KSRTC.Pages;

import org.openqa.selenium.By;

public class seatSelectionPage_Po {


    // Locator for any "Select Seats" button under a bus card
    public static By selectSeatsButton = By.xpath("//div[contains(@class,'selectbutton') and contains(text(),'Select Seats')]");

    // Seat selector
    public static By seat(String seatNumber) {
        return By.xpath("//div[contains(@class,'seatlook') and starts-with(normalize-space(text()), '" + seatNumber + "')]");
    }

    // Boarding Point dropdown button
    public static By boardingPointDropdown = By.xpath("//div[contains(@class,'picklabel') and text()='Select Boarding Point']/..");

    // The single boarding point option
    public static By firstBoardingPointOption = By.xpath("(//div[@class='pick--val'])[1]");

    // Dropping Point dropdown button
    public static By droppingPointDropdown = By.xpath("//div[contains(@class,'picklabel') and text()='Select Dropping Point']/..");

    // The single dropping point option
    public static By firstDroppingPointOption = By.xpath("(//div[@class='drop--val'])[1]");


    // Proceed button
    public static By proceedToPassengerDetailsBtn = By.xpath("//div[contains(@class,'btnPassDetails')]");

}

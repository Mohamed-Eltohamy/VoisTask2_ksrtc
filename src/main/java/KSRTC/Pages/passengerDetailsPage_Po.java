package KSRTC.Pages;

import org.openqa.selenium.By;

public class passengerDetailsPage_Po {

    // Phone number input
    public static By phoneInput = By.name("mobileNo");

    // Email input
    public static By emailInput = By.name("email");

    // Proceed as guest button
    public static By proceedAsGuestButton = By.xpath("//div[@class='navswitchbtn flex-all-c']");

    // Passenger Name input
    public static By passengerNameInput = By.name("paxName[0]");

    // Gender dropdown trigger
    public static By genderDropdown = By.name("paxGender[0]");

    // Gender option (Male / Female / Others)
    public static By genderOption(String gender) {
        return By.xpath("//div[@class='pass--inp--drop onward_gender']//div[contains(text(),'" + gender + "')]");
    }

    // Age input
    public static By passengerAgeInput = By.name("paxAge[0]");

    public static By proceedToCheckoutButton = By.xpath("//div[@class='navswitchbtn flex-all-c' and contains(text(),'Proceed to Checkout')]");

}

package KSRTC.stepDefinitions;

import KSRTC.Pages.passengerDetailsPage_logic;
import io.cucumber.java.en.And;

public class passengerDetailsPage_testSteps {

    @And("the user enters phone {string}")
    public void enterPhone(String phone) {
        passengerDetailsPage_logic.enterPhone(phone);
    }

    @And("the user enters email {string}")
    public void enterEmail(String email) {
        passengerDetailsPage_logic.enterEmail(email);
    }

    @And("the user proceeds as guest")
    public void proceedAsGuest() {
        passengerDetailsPage_logic.clickProceedAsGuest();
    }

    @And("the user enters passenger name {string}")
    public void enterPassengerName(String name) {
        passengerDetailsPage_logic.enterPassengerName(name);
    }

    @And("the user selects gender {string}")
    public void selectPassengerGender(String gender) {
        passengerDetailsPage_logic.selectGender(gender);
    }

    @And("the user enters passenger age {string}")
    public void enterPassengerAge(String age) {
        passengerDetailsPage_logic.enterPassengerAge(age);
    }

    @And("the user proceeds to checkout")
    public void theUserProceedsToCheckout() throws InterruptedException {
        passengerDetailsPage_logic.clickProceedToCheckout();
    }
}

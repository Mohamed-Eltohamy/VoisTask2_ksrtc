package KSRTC.stepDefinitions;

import KSRTC.Pages.seatSelectionPage_logic;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class seatSelectionPage_testSteps {

    @And("the user selects a bus to view seats")
    public void selectBus() {
        seatSelectionPage_logic.clickSelectSeatsButton();
    }

    @And("the user selects seat {string}")
    public void selectSeat(String seatNum) {
        seatSelectionPage_logic.selectSeat(seatNum);
    }

    @And("the user selects boarding point")
    public void selectBoardingPoint() {
        seatSelectionPage_logic.selectBoardingPoint();
    }

    @And("the user selects dropping point")
    public void selectDroppingPoint() {
        seatSelectionPage_logic.selectDroppingPoint();
    }

    @And("the user goes to passenger details page")
    public void goToPassengerDetails() throws InterruptedException {
        seatSelectionPage_logic.proceedToPassengerDetails();
    }
}

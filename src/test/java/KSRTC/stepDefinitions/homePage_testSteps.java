package KSRTC.stepDefinitions;

import KSRTC.Pages.homePage_logic;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class homePage_testSteps {

    @Given("the user is on the KSRTC home page")
    public void UserIsOnHomePage() {
        // Browser already opened in Hooks, so nothing to do here
    }

    @When("the user selects {string} as the departure city")
    public void theUserSelectsAsTheDepartureCity(String cityName) {
        homePage_logic.selectDepartureCity(cityName);
    }

    @And("the user selects {string} as the destination city")
    public void theUserSelectsAsTheDestinationCity(String cityName) {
        homePage_logic.selectDestinationCity(cityName);
    }

    @And("the user selects the travel date {string}")
    public void theUserSelectsTheTravelDate(String travelDate) {
        homePage_logic.selectDate(travelDate);
    }

    @Then("the user clicks on the search buses button")
    public void theUserClicksOnTheSearchBusesButton() {
        homePage_logic.clickSearchBusesButton();
    }
}

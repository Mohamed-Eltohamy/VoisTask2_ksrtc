@FullScenarioFlow
Feature: Seat Selection Page Flow

  Scenario Outline: Complete full bus booking process

    Given the user is on the KSRTC home page
    When the user selects "<fromCity>" as the departure city
    And the user selects "<toCity>" as the destination city
    And the user selects the travel date "<travelDate>"
    Then the user clicks on the search buses button

    # Select bus & seat
    And the user selects a bus to view seats
    And the user selects seat "<seatNumber>"

    # Boarding & dropping
    And the user selects boarding point
    And the user selects dropping point
    And the user goes to passenger details page

    # Passenger details
    And the user enters phone "<phone>"
    And the user enters email "<email>"
    And the user proceeds as guest
    And the user enters passenger name "<passengerName>"
    And the user selects gender "<gender>"
    And the user enters passenger age "<age>"
    And the user proceeds to checkout

    Examples:
      | fromCity       | toCity    | travelDate  | seatNumber | phone      | email         | passengerName | gender | age |
      | Chikkamagaluru | Bengaluru | 25-Nov-2025 | 40         | 6789125987 | test@mail.com | Mohamed       | Male   | 26  |

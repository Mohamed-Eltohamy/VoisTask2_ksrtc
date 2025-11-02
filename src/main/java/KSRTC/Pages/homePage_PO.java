package KSRTC.Pages;

import org.openqa.selenium.By;

public class homePage_PO {

    // Locators for leaving from City selection
    public static By departureCityDropdown = By.xpath("//span[text()='Select Departure City']/parent::a");
    public static By searchCityInput = By.xpath("//div[@class='chosen-search']/input");
    public static By cityFromList(String cityName) {
        return By.xpath("//li[contains(@class,'active-result') and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + cityName.toLowerCase() + "')]");
    }

    // Locators for going to City selection
    public static By destinationCityDropdown = By.xpath("//span[text()='Select Destination City']/parent::a");
    public static By destinationSearchInput = By.xpath("//div[@id='toCity_chosen']//div[@class='chosen-search']/input");

    public static By destinationCityFromList(String cityName) {
        return By.xpath("//div[@id='toCity_chosen']//li[contains(@class,'active-result') and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
                + cityName.toLowerCase() + "')]");
    }


    // Locators for date selection

    public static By departDateInput = By.id("departDate");
    public static By calendarMonthYear = By.xpath("//div[@id='ui-datepicker-div']//div[@class='ui-datepicker-title']");
    public static By nextMonthBtn = By.xpath("//a[@class='ui-datepicker-next']");
    public static By prevMonthBtn = By.xpath("//a[@class='ui-datepicker-prev']");

    public static By dayCell(String day) {
        return By.xpath("//div[@id='ui-datepicker-div']//a[text()='" + day + "']");
    }

    // Locator for Search Buses button
    public static By searchBusesBtn = By.id("submitSearch");


}

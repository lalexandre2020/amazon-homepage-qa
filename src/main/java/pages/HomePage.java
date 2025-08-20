package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By searchBox = By.id("twotabsearchtextbox");
    private By searchSuggestions = By.cssSelector(".s-suggestion");
    private By navigationMenu = By.id("nav-main");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void enterSearchTerm(String term) {
        type(searchBox, term);
    }

    public boolean isSuggestionDisplayed() {
        return driver.findElements(searchSuggestions).size() > 0;
    }

    public boolean isNavigationMenuVisible() {
        return driver.findElement(navigationMenu).isDisplayed();
    }
}
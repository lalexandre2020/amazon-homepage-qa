package tests;

import org.testng.annotations.*;
import pages.HomePage;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertTrue;

public class AutocompleteTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.com.br");
        homePage = new HomePage(driver);
    }

    @Test
    public void testAutocompleteSuggestions() throws InterruptedException {
        homePage.enterSearchTerm("livro");
        Thread.sleep(2000);
        assertTrue(homePage.isSuggestionDisplayed(), "Sugestões de pesquisa não aparecem!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
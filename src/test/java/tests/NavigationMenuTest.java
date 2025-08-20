package tests;

import org.testng.annotations.*;
import pages.HomePage;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertTrue;

public class NavigationMenuTest {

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
    public void testNavigationMenuVisible() {
        assertTrue(homePage.isNavigationMenuVisible(), "Menu de navegação não está visível!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
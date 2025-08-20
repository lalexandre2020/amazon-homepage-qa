package tests;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertTrue;

public class PerformanceTest {

    private WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void testPageLoadTime() {
        long start = System.currentTimeMillis();
        driver.get("https://www.amazon.com.br");
        long loadTime = System.currentTimeMillis() - start;
        System.out.println("Tempo de carregamento: " + loadTime + "ms");
        assertTrue(loadTime < 5000, "Página demorou mais que 5 segundos para carregar!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.time.Duration;

public class LaunchBrowser {

    @Test
    public void initiateBrowser()
    {
        /*WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");*/



        WebDriverManager.chromedriver().setup();

        // Configure ChromeOptions for headless mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Run in headless mode
        //options.addArguments("--disable-gpu"); // Recommended for Windows
      //  options.addArguments("--window-size=1920,1080"); // Optional: set screen size

        // Initialize WebDriver with headless options
        WebDriver driver = new ChromeDriver(options);

        // Example test: open a website and print the title
        driver.get("https://www.example.com");
        System.out.println("Page Title: " + driver.getTitle());


    }
}

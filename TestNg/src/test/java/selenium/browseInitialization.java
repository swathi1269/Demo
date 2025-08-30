package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class browseInitialization
{
    @Parameters({"URL"})
    @Test
    public void Flight(String url)
    {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    @Test
    public void WebSiteLogin(String url, String username, String password)
    {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@name='inputPassword']")).sendKeys(password);
        driver.findElement(By.xpath("//button[@class='submit signInBtn']")).submit();


    }

}

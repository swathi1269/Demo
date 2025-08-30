package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Objects;

public class WebSiteLoginUsingDataProvider {
    @Test(dataProvider = "getData")
    public void WebsiteLogin(String url, String username,String password) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(url);
        driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@name='inputPassword']")).sendKeys(password);
        driver.findElement(By.xpath("//button[@class='submit signInBtn']")).submit();
        Thread.sleep(3000);

    }

    @DataProvider
    public Object[][] getData()
    {
        Object[][] data=new Object[3][3];

        data[0][0]="https://rahulshettyacademy.com/locatorspractice/";
        data[0][1]="swathiacharya92@gmail.com";
        data[0][2]="rahulshettyacademy";


        data[1][0]="https://rahulshettyacademy.com/locatorspractice/";
        data[1][1]="Bhuvaneshacharya92@gmail.com";
        data[1][2]="rahulshettyacademy";

        data[2][0]="https://rahulshettyacademy.com/locatorspractice/";
        data[2][1]="Arjunacharya92@gmail.com";
        data[2][2]="rahulshettyacademy";

        return data;
    }
}

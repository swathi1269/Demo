package org.example;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

public class TC01 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");


        driver.findElement(By.id("userEmail")).sendKeys("swathi.02@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Swathi@123");
        driver.findElement(By.id("login")).click();

       List<WebElement> products= driver.findElements(By.xpath("//*[@class='card-body']"));
       WebElement prod=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
       prod.findElement(By.xpath("//*[@class='btn w-10 rounded']")).click();

    }
}

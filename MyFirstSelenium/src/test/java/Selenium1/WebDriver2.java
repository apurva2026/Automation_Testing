package Selenium1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriver2 {
    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.google.com");
        
        Thread.sleep(10000); // wait apply
        
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        // System.out.println(driver.getPageSource());
        
        driver.manage().deleteAllCookies();
        
        driver.quit();
    }
}


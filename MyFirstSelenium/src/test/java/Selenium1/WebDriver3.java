package Selenium1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriver3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver;

        String browser = "edge"; // yaha edge ya firefox likho

        if (browser.equals("firefox")) {
            driver = new FirefoxDriver();
        } 
        else if (browser.equals("edge")) {
            driver = new EdgeDriver();
        } 
        else {
            System.out.println("Invalid Browser");
            return;
        }

        driver.get("https://www.google.com");

        Thread.sleep(000);

        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}
package Selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTest {

    public static WebDriver driver;

    // Launch Browser
    static void setup(String browser) 
    {

        switch (browser) 
        {

            case "chrome":
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().deleteAllCookies();

        // Step 2: Navigate to URL
        driver.get("https://automationexercise.com");
    }

    void TestCase7() 
    {

        // Step 3: Verify Home Page is visible successfully
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) 
        {
            System.out.println("Home Page Visible Successfully");
        } 
        else 
        {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click on Test Cases button
        driver.findElement(By.linkText("Test Cases")).click();
                

        // Step 5: Verify user navigated to Test Cases page successfully
        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("test_cases")) 
        {
            System.out.println(
                    "User navigated to Test Cases page successfully");
        } 
        else 
        {
            System.out.println(
                    "Failed to navigate to Test Cases page");
        }

        // Close Browser
        driver.quit();
    }

    public static void main(String[] args) 
    {

        // Step 1: Launch Browser
        setup("chrome");

        VerifyTest obj = new VerifyTest();
        obj.TestCase7();
    }
}
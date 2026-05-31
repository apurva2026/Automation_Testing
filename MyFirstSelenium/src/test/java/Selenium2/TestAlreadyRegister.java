package Selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAlreadyRegister {

    public static WebDriver driver;

    // Launch Browser
    static void setup(String browser) {

        switch (browser) {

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

    void TestCase5() {

        // Step 3: Verify Home Page
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) {
            System.out.println("Home Page Visible Successfully");
        } else {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click Signup / Login button
        driver.findElement(By.linkText("Signup / Login")).click();

        // Step 5: Verify New User Signup! is visible
        WebElement signupText = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
                

        if (signupText.isDisplayed()) {
            System.out.println("New User Signup is visible");
        } else {
            System.out.println("Signup text not visible");
        }

        // Step 6: Enter Name and Already Registered Email
        driver.findElement(By.name("name")).sendKeys("Apurva");
                

        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("apurva13@gmail.com");
        
                

        // Step 7: Click Signup Button
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
        
                

        // Step 8: Verify Error Message
        WebElement errorMsg = driver.findElement(By.xpath("//p[text()='Email Address already exist!']"));
                

        if (errorMsg.isDisplayed()) {
            System.out.println("PASS - Email Address already exist! is visible");
                    
        } else {
            System.out.println("FAIL - Error message not visible");
        }

        // Close Browser
        driver.quit();
    }

    public static void main(String[] args) {

        // Step 1: Launch Browser
        setup("chrome");

        TestAlreadyRegister obj = new TestAlreadyRegister();
        obj.TestCase5();
    }
}
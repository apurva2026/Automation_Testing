package Selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestIncorrect {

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

    void TestCase3() {

        // Step 3: Verify Home Page is visible successfully
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) {
            System.out.println("Home Page Visible Successfully");
        } else {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click on Signup / Login button
        driver.findElement(By.linkText("Signup / Login")).click();

        // Step 5: Verify Login to your account is visible
        WebElement loginText = driver.findElement(By.xpath("//h2[text()='Login to your account']"));

                
        if (loginText.isDisplayed()) {
            System.out.println("Login to your account is visible");
        } else {
            System.out.println("Login text not visible");
        }

        // Step 6: Enter incorrect email address and password
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("apurva10@gmail.com");
        
                
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("apurva10");
        
        
        // Step 7: Click login button
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
        
                
        // Step 8: Verify error 'Your email or password is incorrect!' is visible
        WebElement errorMsg = driver.findElement(
                By.xpath("//p[contains(text(),'Your email or password is incorrect!')]"));

        if (errorMsg.isDisplayed()) {
            System.out.println("Error 'Your email or password is incorrect!' is visible");
        } else {
            System.out.println("Error message not visible");
        }

        // Close Browser
        driver.quit();
    }

    public static void main(String[] args) {

        // Step 1: Launch Browser
        setup("chrome");

        TestIncorrect obj = new TestIncorrect();
        obj.TestCase3();
    }
}
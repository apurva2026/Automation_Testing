package Selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoutTest {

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

    void TestCase4() {

        // Step 3: Verify Home Page
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) {
            System.out.println("Home Page Visible Successfully");
        } else {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click Signup / Login Button
        driver.findElement(By.linkText("Signup / Login")).click();

        // Step 5: Verify Login to your account is visible
        WebElement loginText = driver.findElement(By.xpath("//h2[text()='Login to your account']"));

               
        if (loginText.isDisplayed()) {
            System.out.println("Login to your account is visible");
        } else {
            System.out.println("Login text not visible");
        }

        // Step 6: Enter Email
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("apurva13@gmail.com");
              
                
        // Enter Password
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("apurva10");
                
                
        // Step 7: Click Login Button
        driver.findElement( By.xpath("//button[@data-qa='login-button']")).click();
               
                
        // Step 8: Verify Logged in as username
        WebElement loggedUser = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
                

        if (loggedUser.isDisplayed()) {
            System.out.println("Login PASS");
        } else {
            System.out.println("Login FAIL");
        }

        // Step 9: Click Logout Button
        driver.findElement( By.xpath("//a[contains(text(),'Logout')]")).click();
        
               
        // Step 10: Verify User Navigated to Login Page
        WebElement loginPage = driver.findElement( By.xpath("//h2[text()='Login to your account']"));
               

        if (loginPage.isDisplayed()) {
            System.out.println("Logout PASS - Navigated to Login Page");
        } else {
            System.out.println("Logout FAIL");
        }

        // Close Browser
        driver.quit();
    }

    public static void main(String[] args) {

        // Step 1: Launch Browser
        setup("chrome");

        LogoutTest obj = new LogoutTest();
        obj.TestCase4();
    }
}
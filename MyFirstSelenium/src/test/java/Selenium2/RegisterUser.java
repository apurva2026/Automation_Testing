package Selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterUser {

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

    void TestCase1() {

        // Step 3: Verify Home Page
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) {
            System.out.println("Home Page Visible Successfully");
        } else {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click Signup/Login
        driver.findElement(By.linkText("Signup / Login")).click();

        // Step 5: Verify New User Signup visible
        WebElement signupText = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
               

        if (signupText.isDisplayed()) {
            System.out.println("New User Signup Visible");
        }

        // Step 6: Enter Name and Email
        driver.findElement(By.name("name")).sendKeys("Apurva");
                

        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("apurva13@gmail.com");
                
   
        // Step 7: Click Signup button
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
        
        
        // Step 8: Verify ENTER ACCOUNT INFORMATION
        WebElement accountInfo = driver.findElement(By.xpath("//b[text()='Enter Account Information']"));
                

        if (accountInfo.isDisplayed()) {
            System.out.println("ENTER ACCOUNT INFORMATION Visible");
        }

        // Step 9: Fill Details

        // Title Mrs
        driver.findElement(By.id("id_gender2")).click();

        // Password
        driver.findElement(By.id("password")).sendKeys("apurva10");
                

        // Date of Birth
        Select day = new Select(driver.findElement(By.id("days")));
        day.selectByVisibleText("20");

        Select month = new Select(driver.findElement(By.id("months")));
        month.selectByVisibleText("June");

        Select year = new Select(driver.findElement(By.id("years")));
        year.selectByVisibleText("2002");

        // Step 10: Newsletter checkbox
        driver.findElement(By.id("newsletter")).click();

        // Step 11: Special offers checkbox
        driver.findElement(By.id("optin")).click();

        // Step 12: Fill Address Details
        driver.findElement(By.id("first_name")).sendKeys("Apurva");
                

        driver.findElement(By.id("last_name")).sendKeys("Kumbhare");
                

        driver.findElement(By.id("company")).sendKeys("Stad Company");
                

        driver.findElement(By.id("address1")).sendKeys("Road no. 5");

                
        driver.findElement(By.id("address2")).sendKeys("Rajeev nagar");
                

        Select country = new Select(driver.findElement(By.id("country")));
                
        country.selectByVisibleText("India");

        driver.findElement(By.id("state")).sendKeys("Maharashtra");
                

        driver.findElement(By.id("city")).sendKeys("Nagpur");
                

        driver.findElement(By.id("zipcode")).sendKeys("440001");
                

        driver.findElement(By.id("mobile_number")).sendKeys("9876543210");

                
        // Step 13: Click Create Account
        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
        
                
        // Step 14: Verify ACCOUNT CREATED
        WebElement created = driver.findElement(By.xpath("//b[text()='Account Created!']"));
                

        if (created.isDisplayed()) {
            System.out.println("ACCOUNT CREATED Successfully");
        }

        // Step 15: Click Continue
        driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
        
        
        // Step 16: Verify Logged in as username
        WebElement loggedUser = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
                

        if (loggedUser.isDisplayed()) {
            System.out.println("Login PASS");
        }

        // Step 17: Click Delete Account
        driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
                
                
        // Step 18: Verify ACCOUNT DELETED
        WebElement deleted = driver.findElement(By.xpath("//b[text()='Account Deleted!']"));

                
        if (deleted.isDisplayed()) {
            System.out.println("ACCOUNT DELETED Successfully");
        }

        // Click Continue
        driver.findElement( By.xpath("//a[@data-qa='continue-button']")).click();
        
               
        driver.quit();
    }

    public static void main(String[] args) {

        // Step 1: Launch Browser
        setup("chrome");

        RegisterUser obj = new RegisterUser();
        obj.TestCase1();
    }
}
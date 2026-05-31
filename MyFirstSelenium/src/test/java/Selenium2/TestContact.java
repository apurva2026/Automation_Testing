package Selenium2;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestContact {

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

    void TestCase6() {

        // Step 3: Verify Home Page is visible successfully
        String actualTitle = driver.getTitle();

        if (actualTitle.equals("Automation Exercise")) {
            System.out.println("Home Page Visible Successfully");
        } else {
            System.out.println("Home Page Not Visible");
        }

        // Step 4: Click on Contact Us button
        driver.findElement(By.linkText("Contact us")).click();

        // Step 5: Verify GET IN TOUCH is visible
        WebElement contactText = driver.findElement( By.xpath("//h2[text()='Get In Touch']"));
               

        if (contactText.isDisplayed()) {
            System.out.println("GET IN TOUCH is visible");
        } else {
            System.out.println("GET IN TOUCH is not visible");
        }

        // Step 6: Enter name, email, subject and message
        driver.findElement(By.name("name")).sendKeys("Apurva");
                

        driver.findElement(By.name("email")).sendKeys("apurva13@gmail.com");

                
        driver.findElement(By.name("subject")).sendKeys("Automation Testing");
                

        driver.findElement(By.id("message")).sendKeys("This is a selenium automation test message.");
                

        // Step 7: Upload file
        driver.findElement(By.name("upload_file")).sendKeys("C:\\Users\\HP\\Downloads\\testfile.txt");
                

        // Step 8: Click Submit button
        driver.findElement(By.name("submit")).click();
                

        // Step 9: Click OK button (Alert)
        Alert alert = driver.switchTo().alert();
        alert.accept();

        // Step 10: Verify Success Message
        WebElement successMsg = driver.findElement(By.xpath("//div[@class='status alert alert-success']"));
                

        if (successMsg.isDisplayed()) {
            System.out.println("Success! Your details have been submitted successfully.");
        } else {
            System.out.println("Submission Failed");
        }

        // Step 11: Click Home button
        driver.findElement(By.xpath("//span[text()=' Home']")).click();

        // Verify landed to home page successfully
        String homeTitle = driver.getTitle();

        if (homeTitle.equals("Automation Exercise")) {
            System.out.println("Landed to Home Page Successfully");
        } else {
            System.out.println("Home Page Navigation Failed");
        }

        // Close Browser
        driver.quit();
    }

    public static void main(String[] args) {

        // Step 1: Launch Browser
        setup("chrome");

        TestContact obj = new TestContact();
        obj.TestCase6();
    }
}
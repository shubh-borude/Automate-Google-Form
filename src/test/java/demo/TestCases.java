package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers action; // Wrappers Object

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow testCase01 testCase02... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

    }

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Starting Test Case 1");

        // Initialize Wrappers Object
        action = new Wrappers(driver);

        // Opening google form URL
        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Opened Google Form");
        Thread.sleep(3000);

        // Enter learner name
        action.enterText(By.xpath("(//div[@class='Xb9hP'])[1]/input"), "Crio Learner");
        System.out.println("Entered learner name");
        Thread.sleep(3000);

        // Enter reason to join automation testing
        action.enterText(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"),
                "I want to be the best QA Engineer! " + System.currentTimeMillis() / 1000);
        System.out.println("Entered reason to join automation testing");
        Thread.sleep(3000); 

        // Select Automation Testing Experience
        action.click(By.xpath("//span[text()='0 - 2']"));
        System.out.println("Entered Automation Exp");
        Thread.sleep(3000);

        // Select Automation Tools worked with
        action.click(By.xpath("//span[text()='Java']"));
        System.out.println("Selected java checkbox");
        Thread.sleep(3000);

        action.click(By.xpath("//span[text()='Selenium']"));
        System.out.println("Selected selenium checkbox");
        Thread.sleep(3000);

        action.click(By.xpath("//span[text()='TestNG']"));
        System.out.println("Selected TestNG checkbox");
        Thread.sleep(3000);

        // Select Title from dropdown
        action.click(By.xpath("//span[text()='Choose']"));
        System.out.println("clicked drop down");
        Thread.sleep(3000);

        action.click(By.xpath("//div[@role='option'][@data-value='Mr']"));
        System.out.println("Selected MR from drop down");
        Thread.sleep(3000);

        // Select Date
        LocalDate currentDate = LocalDate.now();
        LocalDate sevenDaysBack = currentDate.minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String date = sevenDaysBack.format(formatter);
        System.out.println(date);

        action.enterText(By.xpath("//input[@type='date']"), date);
        System.out.println("Entered date");
        Thread.sleep(3000);

        // Select Time
        action.enterText(By.xpath("//input[@aria-label='Hour']"), "07");
        action.enterText(By.xpath("//input[@aria-label='Minute']"), "30");
        System.out.println("Entered Time");
        Thread.sleep(3000);

        // Submit Form
        action.click(By.xpath("//span[text()='Submit']"));
        System.out.println("Submitted Form");
        Thread.sleep(3000);

        // Wait for response
        WebElement response = driver
                .findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"));
        System.out.println(response.getText());

        System.out.println("Test Case 1 Completed");
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}
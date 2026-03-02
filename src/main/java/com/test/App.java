package com.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App {

    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Open OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Create Explicit Wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for username field
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // Enter username
        driver.findElement(By.name("username")).sendKeys("Admin");
        System.out.println("Username entered successfully");

        // Enter password
        driver.findElement(By.name("password")).sendKeys("admin123");
        System.out.println("Password entered successfully");

        // Click Login button
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Wait until dashboard loads
        wait.until(ExpectedConditions.urlContains("dashboard"));

        // Wait for Recruitment menu to be visible
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                        By.xpath("//span[text()='Recruitment']")));

        // Click Recruitment
        driver.findElement(By.xpath("//span[text()='Recruitment']")).click();
        System.out.println("Recruitment menu clicked successfully");

        // Add employee
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Add']")));
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
        System.out.println("Add button clicked");

        wait.until(ExpectedConditions.urlContains("addCandidate"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        driver.findElement(By.name("firstName")).sendKeys("Sangeetha");
        driver.findElement(By.name("middleName")).sendKeys("Rajendran");
        driver.findElement(By.name("lastName")).sendKeys("R");
        driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Senior QA Lead']")));
        driver.findElement(By.xpath("//span[text()='Senior QA Lead']")).click();
        driver.findElement(By.xpath("(//input[@placeholder='Type here'])[1]")).sendKeys("sangee@gmail.com");
        driver.findElement(By.xpath("(//input[@placeholder='Type here'])[2]")).sendKeys("1234567890");
        String filePath = "C:\\Users\\Sange\\OneDrive\\Documents\\Sangeetha R\\Sangeetha Rajendran(fresher).pdf";
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(filePath);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down 500 pixels
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000); // Wait for 2 seconds to see the scroll effect (optional)
        driver.findElement(By.xpath("//textarea[@placeholder='Type here']")).sendKeys(
                "Experienced in manual testing, API testing, and automation. Proficient in Selenium WebDriver and Postman. Strong problem-solving skills and attention to detail.");
        driver.findElement(By.className("oxd-checkbox-wrapper")).click();
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
        System.out.println("Candidate added successfully");

        // Search for the added candidate
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                        By.xpath("//span[text()='PIM']")));
        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        wait.until(ExpectedConditions.urlContains("pim"));
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']")));
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Sangee tha R");
        driver.findElement(
                By.xpath("//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input"))
                .sendKeys("12345");
        driver.findElement(By
                .xpath("//label[text()='Employment Status']/ancestor::div[contains(@class,'oxd-input-group')]//input"))
                .click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//option[text()='Full-Time Permanent']")));
        driver.findElement(By.xpath("//option[text()='Full-Time Permanent']")).click();
        driver.findElement(By.xpath("//select[@placeholder='Current Employees Only']")).click();
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//option[text()='Current and Past Employees']")));
        driver.findElement(By.xpath("//option[text()='Current and Past Employees']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Sangeetha R");
        driver.findElement(
                By.xpath("//label[text()='Job Title']/ancestor::div[contains(@class,'oxd-input-group')]//input"))
                .sendKeys("Senior QA Lead");
        driver.findElement(
                By.xpath("//label[text()='Sub Unit']/ancestor::div[contains(@class,'oxd-input-group')]//input"))
                .sendKeys("Engineering");
        driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
        System.out.println("Search performed successfully");

        // Click Leave menu
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement leaveMenu = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Leave']")));
        leaveMenu.click();

        // Click Apply
        WebElement applyTab = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Apply']")));
        applyTab.click();

        // Select Leave Type dropdown
        WebElement leaveTypeDropdown = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-select-text']")));
        leaveTypeDropdown.click();

        // Select first option (example)
        WebElement leaveOption = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//div[@role='option'])[2]")));
        leaveOption.click();

        // Select From Date
        WebElement fromDate = driver.findElement(By.xpath("(//input[@placeholder='yyyy-mm-dd'])[1]"));
        fromDate.sendKeys("2026-03-10");

        // Select To Date
        WebElement toDate = driver.findElement(By.xpath("(//input[@placeholder='yyyy-mm-dd'])[2]"));
        toDate.sendKeys("2026-03-12");

        // Click Apply button
        WebElement applyButton = driver.findElement(By.xpath("//button[@type='submit']"));
        applyButton.click();
        System.out.println("Leave application submitted successfully");

        // Click profile icon
        WebElement profileIcon = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='oxd-userdropdown-tab']")));
        profileIcon.click();

        // Click Logout
        WebElement logoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
        logoutBtn.click();
        System.out.println("Logged out successfully");
        // Small wait to see result (optional)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.close();
        driver.quit();
        System.out.println("Browser closed");
    }
}
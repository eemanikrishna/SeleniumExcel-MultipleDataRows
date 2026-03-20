package org.example.stepdefinitions;
 
import org.example.excel.ExcelReader;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import java.time.Duration;
 
public class FormSteps {
 
    ChromeDriver driver;
 
    String firstName, lastName, email, gender, mobile, subject, hobbies, picture, address, state, city;
 
    @Given("user opens the form website")
    public void openWebsite() {
        driver = new ChromeDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
 
    @When("user enters form details from excel with serial {string}")
    public void fillForm(String serialStr) throws Exception {
     
        int serial = Integer.parseInt(serialStr);
     
        firstName = ExcelReader.getData(serial, 1);
        lastName  = ExcelReader.getData(serial, 2);
        email     = ExcelReader.getData(serial, 3);
        gender    = ExcelReader.getData(serial, 4);
        mobile    = ExcelReader.getData(serial, 5);
        subject   = ExcelReader.getData(serial, 7);
        hobbies   = ExcelReader.getData(serial, 8);
        picture   = ExcelReader.getData(serial, 9);
        address   = ExcelReader.getData(serial, 10);
        state     = ExcelReader.getData(serial, 11);
        city      = ExcelReader.getData(serial, 12);
     
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
     
        driver.findElement(By.xpath("//label[text()='"+gender+"']")).click();
        driver.findElement(By.id("userNumber")).sendKeys(mobile);
     
        ((JavascriptExecutor)driver).executeScript("window.scrollBy(0,500)");
     
        driver.findElement(By.id("subjectsInput")).sendKeys(subject);
        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);
     
        // hobbies split
        String[] hobbyList = hobbies.split(",");
        for (String hobby : hobbyList) {
            driver.findElement(By.xpath("//label[text()='"+hobby.trim()+"']")).click();
        }
     
        driver.findElement(By.id("uploadPicture")).sendKeys(picture);
        driver.findElement(By.id("currentAddress")).sendKeys(address);
     
        driver.findElement(By.id("state")).click();
        driver.findElement(By.xpath("//div[text()='"+state+"']")).click();
     
        driver.findElement(By.id("city")).click();
        driver.findElement(By.xpath("//div[text()='"+city+"']")).click();
    }
 
    @And("user submits the form")
    public void submitForm() {
        driver.findElement(By.id("submit")).click();
    }
 
    @Then("form should be submitted successfully")
    public void verifySubmission() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}
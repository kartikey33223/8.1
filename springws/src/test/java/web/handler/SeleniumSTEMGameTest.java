package web.handler;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumSTEMGameTest {

    private WebDriver driver;

    private WebDriver getDriver() {

        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        return driver;
    }

    @Before
    public void setUp() {
        driver = getDriver();
    }

    @Test
    public void testLoginPageOpens() {
        driver.get("http://127.0.0.1:8081/login");

        String pageSource = driver.getPageSource();

        Assert.assertTrue(pageSource.contains("Login") || pageSource.contains("login"));
    }

    @Test
    public void testInvalidLoginShowsErrorMessage() {
        driver.get("http://127.0.0.1:8081/login");

        driver.findElement(By.name("username")).sendKeys("wronguser");
        driver.findElement(By.name("passwd")).sendKeys("wrongpass");
        driver.findElement(By.name("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String pageSource = driver.getPageSource();

        Assert.assertTrue(pageSource.contains("Incorrect credentials"));
    }

    @Test
    public void testValidLoginGoesToQ1() {
        driver.get("http://127.0.0.1:8081/login");

        driver.findElement(By.name("username")).sendKeys("ahsan");
        driver.findElement(By.name("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.name("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("/q1"));
    }

    @Test
    public void testQ1WrongAnswerStaysOnQ1() {
        loginSuccessfully();

        driver.findElement(By.name("number1")).sendKeys("5");
        driver.findElement(By.name("number2")).sendKeys("3");
        driver.findElement(By.name("result")).sendKeys("100");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String currentUrl = driver.getCurrentUrl();
        String pageSource = driver.getPageSource();

        Assert.assertTrue(currentUrl.contains("/q1"));
        Assert.assertTrue(pageSource.contains("Wrong or empty answer"));
    }

    @Test
    public void testQ1CorrectAnswerGoesToQ2() {
        loginSuccessfully();

        driver.findElement(By.name("number1")).sendKeys("5");
        driver.findElement(By.name("number2")).sendKeys("3");
        driver.findElement(By.name("result")).sendKeys("8");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("/q2"));
    }

    @Test
    public void testQ2CorrectAnswerGoesToQ3() {
        loginSuccessfully();

        // Q1: 5 + 3 = 8
        driver.findElement(By.name("number1")).sendKeys("5");
        driver.findElement(By.name("number2")).sendKeys("3");
        driver.findElement(By.name("result")).sendKeys("8");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Q2: 10 - 4 = 6
        driver.findElement(By.name("number1")).sendKeys("10");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("6");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("/q3"));
    }

    @Test
    public void testQ3CorrectAnswerShowsCompletionMessage() {
        loginSuccessfully();

        // Q1: 5 + 3 = 8
        driver.findElement(By.name("number1")).sendKeys("5");
        driver.findElement(By.name("number2")).sendKeys("3");
        driver.findElement(By.name("result")).sendKeys("8");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Q2: 10 - 4 = 6
        driver.findElement(By.name("number1")).sendKeys("10");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("6");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Q3: 6 * 7 = 42
        driver.findElement(By.name("number1")).sendKeys("6");
        driver.findElement(By.name("number2")).sendKeys("7");
        driver.findElement(By.name("result")).sendKeys("42");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String pageSource = driver.getPageSource();

        Assert.assertTrue(pageSource.contains("STEM game completed successfully"));
    }

    private void loginSuccessfully() {
        driver.get("http://127.0.0.1:8081/login");

        driver.findElement(By.name("username")).sendKeys("ahsan");
        driver.findElement(By.name("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.name("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
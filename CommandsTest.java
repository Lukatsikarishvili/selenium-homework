package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommandsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    void testDynamicControlsAndDragDrop() {
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        WebElement inputField = driver.findElement(By.cssSelector("#input-example input"));
        wait.until(ExpectedConditions.elementToBeClickable(inputField));

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        if (inputField.isEnabled() && message.getText().equals("It's enabled!")) {
            System.out.println("✅ Input field enabled and text visible");
        }

        enableButton = driver.findElement(By.xpath("//button[text()='Disable']"));
        if (enableButton.isDisplayed()) {
            System.out.println("✅ Button text changed successfully");
        }

        inputField.sendKeys("Bootcamp");
        inputField.clear();

        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        int aY = columnA.getLocation().getY();
        int bY = columnB.getLocation().getY();

        if (aY == bY) {
            System.out.println("✅ Columns A and B aligned successfully");
        } else {
            System.out.println("❌ Columns not aligned");
        }
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}

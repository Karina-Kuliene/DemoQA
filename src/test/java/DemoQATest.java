import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DemoQATest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Test
    void registration() throws InterruptedException {
        driver.findElement(By.cssSelector("#firstName")).sendKeys("Jonas");
        driver.findElement(By.cssSelector("#lastName")).sendKeys("Jonauskas");
        driver.findElement(By.cssSelector("#userEmail")).sendKeys("jonas@example.com");
        driver.findElement(By.cssSelector("#gender-radio-1")).click();
        driver.findElement(By.cssSelector("#userNumber")).sendKeys("1234567898");
//        driver.findElement(By.cssSelector("#dateOfBirthInput")).clear();
//        driver.findElement(By.cssSelector("#dateOfBirthInput")).sendKeys("12 June 2000");
        driver.findElement(By.cssSelector("#dateOfBirthInput")).click();
//        Thread.sleep(1000);
        Select monthSelect = new Select(driver.findElement(By.cssSelector(".react-datepicker__month-select")));
        monthSelect.selectByVisibleText("June");
        Select yearSelect = new Select(driver.findElement(By.cssSelector(".react-datepicker__year-select")));
        yearSelect.selectByVisibleText("2000");
        driver.findElement(By.cssSelector(".react-datepicker__day")).click();
        driver.findElement(By.cssSelector("#subjectsInput")).sendKeys("Maths");
        driver.findElement(By.cssSelector("#subjectsInput")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("#hobbies-checkbox-2")).click();
        driver.findElement(By.cssSelector("#uploadPicture")).sendKeys("C:\\Users\\D1PT\\Desktop\\screenshots\\Screenshot_34.png");
        driver.findElement(By.cssSelector("#currentAddress")).sendKeys("123 Jonausku gatve");
        driver.findElement(By.cssSelector("#react-select-3-input")).click();
        driver.findElement(By.cssSelector("#react-select-3-input")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.cssSelector("#react-select-3-input")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("#react-select-4-input")).click();
        driver.findElement(By.cssSelector("#react-select-4-input")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("#submit")).click();

        assertEquals("Thanks for submitting the form", driver.findElement(By.cssSelector("#example-modal-sizes-title-lg")).getText());
    }



    @AfterEach
    void tearDown() {
        driver.quit();
    }
}

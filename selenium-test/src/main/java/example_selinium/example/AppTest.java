package example_selinium.example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppTest {
    public static void main(String[] args) {
        // Usually leave webdriver.chrome.driver unset. Selenium Manager will find
        // and download a ChromeDriver matching your installed Chrome version.
        // If automatic download is blocked, install a matching ChromeDriver and
        // uncomment the next line, changing the path to its real location:
        // System.setProperty("webdriver.chrome.driver", "C:\\Users\\koush\\Downloads\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://fast.com/");
            System.out.println("Opened: " + driver.getCurrentUrl());

            // fast.com updates its result after the page first appears.
            String speed = new WebDriverWait(driver, Duration.ofSeconds(90))
                    .until(browser -> {
                        String value = browser.findElement(By.id("speed-value")).getText();
                        return value.isEmpty() || "0".equals(value) ? null : value;
                    });
            System.out.println("Speed: " + speed + " Mbps");
        } finally {
            // Close the browser once, even if loading the page fails.
            driver.quit();
        }
    }
}

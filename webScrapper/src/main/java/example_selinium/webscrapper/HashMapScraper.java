package example_selinium.webscrapper;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HashMapScraper {
    private static final String ARTICLE_URL =
            "https://www.geeksforgeeks.org/java/java-util-hashmap-in-java-with-examples/";

    public static void main(String[] args) {
        // Use Selenium Manager to get the ChromeDriver matching installed Chrome.
        // Only if automatic driver download is blocked, uncomment this line and
        // change it to the path of a ChromeDriver with the same major version as Chrome:
        // System.setProperty("webdriver.chrome.driver", "C:\\Users\\koush\\Downloads\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        try {
            driver.get(ARTICLE_URL);

            // Wait for article text; an immediate findElement can run before it loads.
            String paragraph = new WebDriverWait(driver, Duration.ofSeconds(45))
                    .until(browser -> findHashMapParagraph(browser));

            System.out.println("Page: " + driver.getTitle());
            System.out.println("Source: " + driver.getCurrentUrl());
            System.out.println("What is a HashMap?\n" + paragraph);
        } finally {
            driver.quit();
        }
    }

    private static String findHashMapParagraph(WebDriver browser) {
        // Prefer paragraphs inside the article. The second selector handles layout changes.
        List<WebElement> paragraphs = browser.findElements(
                By.cssSelector("article p, main p, .article--viewer_content p"));
        String answer = firstRelevantParagraph(paragraphs);
        if (answer != null) {
            return answer;
        }
        return firstRelevantParagraph(browser.findElements(By.tagName("p")));
    }

    private static String firstRelevantParagraph(List<WebElement> paragraphs) {
        for (WebElement element : paragraphs) {
            String text = element.getText().replaceAll("\\s+", " ").trim();
            if (text.length() >= 100 && text.toLowerCase().contains("hashmap")) {
                return text;
            }
        }
        return null; // WebDriverWait retries until a suitable paragraph appears.
    }
}

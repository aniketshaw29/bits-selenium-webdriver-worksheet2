package launching;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Worksheet-2 : Basic Selenium WebDriver demonstration.
 *
 * Launches the Google Chrome browser, navigates to google.com, prints a
 * confirmation message to the console, then closes the browser.
 *
 * This is the "hello world" of Selenium WebDriver and corresponds to the
 * sample shown in the lab worksheet (Question 4 / Question 5).
 */
public class GoogleTest {

    public static void main(String[] args) {
        // Selenium Manager (bundled with Selenium 4.6+) auto-resolves the
        // ChromeDriver binary, so no System.setProperty(...) line is needed.
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println("Page title : " + driver.getTitle());
        System.out.println("Google Chrome launched successfully");

        driver.quit();
    }
}

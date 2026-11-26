package launching;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Worksheet-2 : Equivalence Class Partitioning (ECP) verified with Selenium.
 *
 * The System Under Test is the local web form web/ageEligibility.html.
 *
 * Business rule for the "Age Eligibility" field:
 *     Eligible      : 18 <= age <= 60
 *     Not Eligible  : age < 18  OR  age > 60
 *     Invalid input : empty or non-numeric
 *
 * Equivalence classes (one representative per class) + boundary values:
 *
 *   EC1  age < 18            invalid   -> 10   expect "Not Eligible"
 *   EC2  18 <= age <= 60     valid     -> 35   expect "Eligible"
 *   EC3  age > 60            invalid   -> 70   expect "Not Eligible"
 *   EC4  non-numeric / empty invalid   -> "abc" expect "Invalid input"
 *
 *   BVA  17 (just below)               -> "Not Eligible"
 *   BVA  18 (lower boundary)           -> "Eligible"
 *   BVA  60 (upper boundary)           -> "Eligible"
 *   BVA  61 (just above)               -> "Not Eligible"
 *
 * Selenium drives the browser for each input, reads the actual result text,
 * compares it against the expected result, and prints PASS / FAIL.
 */
public class AgeEligibilityECPTest {

    public static void main(String[] args) {
        // Test data: {age input, expected result, equivalence-class label}
        String[][] testCases = {
            {"10",  "Not Eligible",  "EC1  age < 18          (invalid)"},
            {"35",  "Eligible",      "EC2  18..60            (valid)"},
            {"70",  "Not Eligible",  "EC3  age > 60          (invalid)"},
            {"abc", "Invalid input", "EC4  non-numeric       (invalid)"},
            {"17",  "Not Eligible",  "BVA  17 (lower - 1)"},
            {"18",  "Eligible",      "BVA  18 (lower boundary)"},
            {"60",  "Eligible",      "BVA  60 (upper boundary)"},
            {"61",  "Not Eligible",  "BVA  61 (upper + 1)"}
        };

        // Resolve the local HTML form to an absolute file:// URL.
        String formUrl = new File("web/ageEligibility.html").getAbsoluteFile().toURI().toString();

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        int passed = 0;
        int failed = 0;

        System.out.println("=================================================================");
        System.out.println(" Equivalence Class Partitioning - Selenium WebDriver verification");
        System.out.println(" SUT : " + formUrl);
        System.out.println("=================================================================");
        System.out.printf("%-30s | %-8s | %-13s | %-13s | %s%n",
                "Equivalence Class", "Input", "Expected", "Actual", "Result");
        System.out.println("-----------------------------------------------------------------");

        try {
            for (String[] tc : testCases) {
                String input    = tc[0];
                String expected = tc[1];
                String ecLabel  = tc[2];

                driver.get(formUrl);

                WebElement ageField  = driver.findElement(By.id("age"));
                WebElement checkBtn   = driver.findElement(By.id("checkBtn"));

                ageField.clear();
                ageField.sendKeys(input);
                checkBtn.click();

                String actual = driver.findElement(By.id("result")).getText().trim();

                boolean ok = expected.equals(actual);
                if (ok) {
                    passed++;
                } else {
                    failed++;
                }

                System.out.printf("%-30s | %-8s | %-13s | %-13s | %s%n",
                        ecLabel, input, expected, actual, ok ? "PASS" : "FAIL");
            }
        } finally {
            driver.quit();
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.println(" Total : " + testCases.length + "   Passed : " + passed + "   Failed : " + failed);
        System.out.println("=================================================================");
    }
}

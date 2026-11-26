# Software Testing Methodology — Laboratory Work Sheet 2
## Selenium WebDriver (Automation Testing) + Equivalence Class Technique

**Department of Computer Science and Information Technology — BITS Pilani WILP**
**Weightage:** 5 Marks  **Start:** 19-11-2026  **End:** 24-11-2026

---

## ✳️ Fill in the details

| Sl. No | Name as appeared in Taxila | BITS ID No. |
|--------|----------------------------|-------------|
| 1      | _<your name>_              | _<your BITS ID>_ |

> ⚠️ Every screenshot must show your **Taxila name** and **BITS ID**, captured **full screen
> with your username visible**, on the **Prayogshala virtual lab**. Screenshots without a
> username / taken outside Prayogshala will not be evaluated.

---

## Objective
Formulate test cases using the **Equivalence Class Technique** and verify the designed test
cases using **Automated Testing with Selenium WebDriver**.

---

# Table of Inspection Report

## Q1. Prayogshala / Virtual Lab usage screenshot *(before implementing Worksheet-2)* — **(−1)**

**Procedure:** Log in to https://prayogshala.bits-pilani.ac.in, launch the assigned Windows
lab machine, and take a screenshot of the running virtual desktop **before** you start the work.

> 📸 **Screenshot slot:**
>
> _(paste the Prayogshala desktop screenshot here — username visible)_

---

## Q2. How to install the Selenium WebDriver — **(1)**

**Procedure:** Full steps in [`docs/01-install-selenium-webdriver.md`](docs/01-install-selenium-webdriver.md).

Summary:
1. Verify JDK (`java -version`) and Chrome are present on the lab machine.
2. Download the **Selenium Java client** from https://www.selenium.dev/downloads/ (Java binding).
3. Extract `selenium-java-4.x.x.zip` to `C:\selenium\` → gives the main JAR + a `lib\` folder.
4. ChromeDriver is **auto-resolved by Selenium Manager** (Selenium 4.6+) — no manual driver needed.

> 📸 **Screenshot slot:**
>
> _(Selenium download page or the extracted `selenium-java` folder — username visible)_

---

## Q3. Building the Selenium WebDriver in Eclipse — **(1)**

**Procedure:** Full steps in [`docs/02-build-selenium-in-eclipse.md`](docs/02-build-selenium-in-eclipse.md).

Summary:
1. **File → New → Java Project** → `SeleniumProject`.
2. Create package `launching` → class `GoogleTest`.
3. **Right-click project → Build Path → Configure Build Path → Libraries → Add External JARs**
   → add the main `selenium-java` JAR **and every JAR in `lib\`** → **Apply and Close**.
4. A **Referenced Libraries** node appears; `import org.openqa.selenium.*;` resolves with no errors.

> 📸 **Screenshot slot:**
>
> _(Configure Build Path → Libraries, or Referenced Libraries node — username visible)_

---

## Q4. Writing the code — **(1)**

**Code:** two programs are provided.

### (a) Basic browser-launch test — [`src/launching/GoogleTest.java`](src/launching/GoogleTest.java)
```java
package launching;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Page title : " + driver.getTitle());
        System.out.println("Google Chrome launched successfully");
        driver.quit();
    }
}
```

### (b) Equivalence-class test — [`src/launching/AgeEligibilityECPTest.java`](src/launching/AgeEligibilityECPTest.java)
Drives the local form [`web/ageEligibility.html`](web/ageEligibility.html) with one input per
equivalence class and asserts each result (see the test-case table below). See the full file for
the complete source.

### Equivalence Class design (Age Eligibility: valid 18–60)
| Class | Range | Representative | Expected | Type |
|-------|-------|----------------|----------|------|
| EC1 | age < 18 | 10 | Not Eligible | Invalid |
| EC2 | 18 ≤ age ≤ 60 | 35 | Eligible | Valid |
| EC3 | age > 60 | 70 | Not Eligible | Invalid |
| EC4 | non-numeric / empty | `abc` | Invalid input | Invalid |
| BVA | 17 (lower − 1) | 17 | Not Eligible | Boundary |
| BVA | 18 (lower boundary) | 18 | Eligible | Boundary |
| BVA | 60 (upper boundary) | 60 | Eligible | Boundary |
| BVA | 61 (upper + 1) | 61 | Not Eligible | Boundary |

> 📸 **Screenshot slot:**
>
> _(Eclipse editor showing your code — username visible)_

---

## Q5. Output — **(1)**

**Procedure & expected output:** [`docs/03-run-and-output.md`](docs/03-run-and-output.md).

Run each file via **Right-click → Run As → Java Application**.

- `GoogleTest` → Chrome opens google.com; Console prints `Google Chrome launched successfully`.
- `AgeEligibilityECPTest` → Console prints the PASS/FAIL table — **Total 8, Passed 8, Failed 0**.

> 📸 **Screenshot slot:**
>
> _(Eclipse Console output + launched Chrome window — full screen, username visible)_

---

## Summary
| Deliverable | Status |
|-------------|--------|
| Install procedure | ✅ documented |
| Eclipse build procedure | ✅ documented |
| Selenium code (basic launch) | ✅ provided |
| Equivalence-class Selenium test + SUT form | ✅ provided |
| Output procedure + expected results | ✅ documented |
| Prayogshala / Eclipse screenshots | ⏳ **you capture in the lab** (username + BITS ID visible) |

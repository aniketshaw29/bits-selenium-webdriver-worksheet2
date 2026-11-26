# Q5 — Running the Test & Output

> **Marks: 1** — Procedure + Screenshot

This covers **running** the Selenium code written in Q4 and capturing the output.

---

## A. Running the basic browser-launch test (`GoogleTest.java`)

### Procedure
1. In Eclipse, open `src/launching/GoogleTest.java`.
2. Right-click anywhere in the editor → **Run As → Java Application**.
3. Observe:
   - A **Google Chrome** window opens and navigates to `https://www.google.com`.
   - The Eclipse **Console** prints:
     ```
     Page title : Google
     Google Chrome launched successfully
     ```
   - The browser then closes (because of `driver.quit()`).

### Expected console output
```
Page title : Google
Google Chrome launched successfully
```

---

## B. Running the Equivalence-Class test (`AgeEligibilityECPTest.java`)

This test opens the local form `web/ageEligibility.html` and drives it with one input per
equivalence class, verifying each result automatically.

### Procedure
1. Make sure `web/ageEligibility.html` is present in the project (it is loaded via a
   `file://` URL, so **no internet is required**).
2. Open `src/launching/AgeEligibilityECPTest.java`.
3. Right-click → **Run As → Java Application**.
4. Chrome opens and closes several times (once per test case). Read the **Console** for the
   PASS/FAIL table.

### Expected console output
```
=================================================================
 Equivalence Class Partitioning - Selenium WebDriver verification
 SUT : file:/.../web/ageEligibility.html
=================================================================
Equivalence Class              | Input    | Expected      | Actual        | Result
-----------------------------------------------------------------
EC1  age < 18          (invalid)| 10       | Not Eligible  | Not Eligible  | PASS
EC2  18..60            (valid)  | 35       | Eligible      | Eligible      | PASS
EC3  age > 60          (invalid)| 70       | Not Eligible  | Not Eligible  | PASS
EC4  non-numeric       (invalid)| abc      | Invalid input | Invalid input | PASS
BVA  17 (lower - 1)             | 17       | Not Eligible  | Not Eligible  | PASS
BVA  18 (lower boundary)        | 18       | Eligible      | Eligible      | PASS
BVA  60 (upper boundary)        | 60       | Eligible      | Eligible      | PASS
BVA  61 (upper + 1)             | 61       | Not Eligible  | Not Eligible  | PASS
-----------------------------------------------------------------
 Total : 8   Passed : 8   Failed : 0
=================================================================
```

---

## Running from the command line (optional, without Eclipse)
If Selenium JARs are collected into a single `lib/` folder:
```cmd
:: compile
javac -cp "lib\*" -d out src\launching\*.java

:: run basic launch test
java -cp "out;lib\*" launching.GoogleTest

:: run equivalence-class test (run from the project root so web\ resolves)
java -cp "out;lib\*" launching.AgeEligibilityECPTest
```
(On macOS/Linux use `:` instead of `;` as the classpath separator.)

---

## Troubleshooting
| Symptom | Fix |
|---------|-----|
| `ClassNotFoundException: org.openqa.selenium...` | JARs not on build path → redo Q3. |
| `SessionNotCreatedException ... version` | Chrome/driver mismatch → let Selenium Manager handle it (remove manual driver), or download matching ChromeDriver. |
| Chrome opens then instantly closes with no output | Normal — `driver.quit()` closes it; read the **Console**, not the browser. |
| ECP test can't find the form | Run from the **project root** so `web/ageEligibility.html` resolves, or hard-code an absolute path. |

---

### 📸 Screenshot to capture (with your Taxila name + BITS ID visible)
- The Eclipse **Console** showing the output (the `Google Chrome launched successfully`
  message and/or the PASS/FAIL equivalence-class table), ideally with the launched Chrome
  window also visible — full screen, username visible.

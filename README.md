# BITS Pilani WILP – Software Testing Methodology
## Lab Worksheet 2: Selenium WebDriver Automation Testing

**Course:** Software Testing Methodology
**Worksheet:** 2
**Marks:** 5
**Platform:** BITS Prayogshala Virtual Lab (Eclipse IDE + JDK + Chrome)

---

## Objective
Formulate test cases using the **Equivalence Class Technique** and verify them using
**Automated Testing with Selenium WebDriver**.

---

## Repository Structure
```
├── WORKSHEET2_REPORT.md               # Inspection report (Q1–Q5) with screenshot slots
├── README.md
├── src/
│   └── launching/
│       ├── GoogleTest.java            # Q4(a) basic browser launch (matches worksheet sample)
│       └── AgeEligibilityECPTest.java # Q4(b) equivalence-class automation test
├── web/
│   └── ageEligibility.html            # Local SUT form driven by the ECP test (offline)
└── docs/
    ├── 01-install-selenium-webdriver.md   # Q2 install procedure
    ├── 02-build-selenium-in-eclipse.md    # Q3 Eclipse build-path procedure
    └── 03-run-and-output.md               # Q5 run + expected output
```

---

## What's included
- **Two Selenium programs:**
  1. `GoogleTest.java` — launches Chrome, opens google.com, prints a confirmation (the classic
     Selenium "hello world" matching the worksheet sample).
  2. `AgeEligibilityECPTest.java` — applies the **Equivalence Class Technique**: it drives a local
     HTML form with one representative input per equivalence class (plus boundary values) and
     automatically verifies each result, printing a PASS/FAIL table.
- **A local SUT** (`web/ageEligibility.html`) so the ECP test runs **fully offline** inside the
  locked virtual lab — no external website needed.
- **Step-by-step procedures** for install, Eclipse build, and run/output.

---

## Equivalence Classes tested (Age Eligibility, valid range 18–60)
| Class | Input | Expected |
|-------|-------|----------|
| age < 18 (invalid) | 10 | Not Eligible |
| 18–60 (valid) | 35 | Eligible |
| age > 60 (invalid) | 70 | Not Eligible |
| non-numeric (invalid) | abc | Invalid input |
| BVA 17 / 18 / 60 / 61 | 17,18,60,61 | Not Eligible / Eligible / Eligible / Not Eligible |

---

## Quick start (Eclipse)
1. Install Selenium → `docs/01-install-selenium-webdriver.md`
2. Create `SeleniumProject`, add Selenium JARs to the build path → `docs/02-build-selenium-in-eclipse.md`
3. Add the `launching` package and the two `.java` files; add the `web/` folder at the project root.
4. Right-click each file → **Run As → Java Application** → see `docs/03-run-and-output.md`.

> Selenium 4.6+ bundles **Selenium Manager**, so ChromeDriver is auto-downloaded — no
> `System.setProperty(...)` driver line required.

---

## ⚠️ Screenshots (your part, in the lab)
All five screenshot slots in `WORKSHEET2_REPORT.md` must be captured **on Prayogshala**, full
screen, with your **Taxila name + BITS ID visible**. Screenshots without a username, or taken
outside the Prayogshala platform, will not be evaluated.

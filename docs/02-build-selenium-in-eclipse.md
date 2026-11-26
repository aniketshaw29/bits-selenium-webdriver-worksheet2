# Q3 — Building the Selenium WebDriver in Eclipse

> **Marks: 1** — Procedure + Screenshot

"Building the Selenium WebDriver in Eclipse" means creating a Java project and **adding the
Selenium JARs (downloaded in Q2) to the project's Build Path** so the `org.openqa.selenium.*`
imports resolve and the project compiles.

---

## Step-by-step procedure

### 1. Create a new Java project
1. Open **Eclipse IDE**.
2. **File → New → Java Project**.
3. Project name: `SeleniumProject` → **Finish**.
   (If prompted about `module-info.java`, click **Don't Create**.)

### 2. Create a package and class
1. Right-click the project's **`src`** folder → **New → Package** → name it `launching`.
2. Right-click the `launching` package → **New → Class**.
3. Class name: `GoogleTest`, tick **public static void main(String[] args)** → **Finish**.

### 3. Add the Selenium JARs to the Build Path  ← the "build" step
1. Right-click the project → **Build Path → Configure Build Path…**
2. Go to the **Libraries** tab → select **Classpath** → click **Add External JARs…**
3. Navigate to your extracted Selenium folder (`C:\selenium\selenium-java-4.x.x\`):
   - select the main **`selenium-java-4.x.x.jar`**, and
   - open the **`lib\`** sub-folder and select **all** the JARs inside it.
4. Click **Open**, then **Apply and Close**.
5. A **Referenced Libraries** node now appears in the Package Explorer listing the Selenium JARs.

### 4. Verify the build
- Add the import `import org.openqa.selenium.WebDriver;` at the top of `GoogleTest.java`.
- If Eclipse shows **no red error markers** on the import, the Selenium WebDriver is
  correctly built into the project. ✅

---

## Alternative (Maven project in Eclipse)
1. **File → New → Maven Project** (or convert an existing project: right-click → **Configure →
   Convert to Maven Project**).
2. Add the `selenium-java` dependency (see `docs/01-install-selenium-webdriver.md`).
3. **Project → right-click → Maven → Update Project** — Eclipse downloads the JARs into
   *Maven Dependencies* automatically (no manual Add External JARs needed).

---

### 📸 Screenshot to capture (with your Taxila name + BITS ID visible)
- Eclipse **Configure Build Path → Libraries** tab showing the added Selenium JARs, **or**
  the Package Explorer showing the **Referenced Libraries** node expanded with the Selenium JARs.

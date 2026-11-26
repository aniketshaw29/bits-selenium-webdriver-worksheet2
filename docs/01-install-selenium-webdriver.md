# Q2 — How to Install Selenium WebDriver

> **Marks: 1** — Procedure + Screenshot
>
> Platform: BITS **Prayogshala** Virtual Lab (Windows desktop with Eclipse IDE + JDK pre-installed).

Selenium WebDriver is distributed as a set of Java `.jar` libraries. "Installing" it on
the Prayogshala Windows machine means **downloading the Selenium Java client JARs** and keeping
them in a known folder so they can later be added to the Eclipse project build path (Q3).

---

## Step-by-step procedure

### 1. Confirm Java is available
Open **Command Prompt** and verify the JDK:
```cmd
java -version
javac -version
```
Both commands should print a version (e.g. `java version "17.x"`). Selenium 4 needs Java 8+.

### 2. Confirm the browser is installed
Selenium drives a real browser. Confirm **Google Chrome** is present
(Start → type *Chrome*). Note the Chrome version from
`chrome://settings/help` — Selenium Manager will auto-match the driver to it.

### 3. Download the Selenium Java client
1. Open a browser and go to the official site: **https://www.selenium.dev/downloads/**
2. Under **Selenium Client & WebDriver Language Bindings → Java**, click **Download**.
   This gives a zip such as `selenium-java-4.x.x.zip`.
3. **Extract** the zip into a dedicated folder, e.g.
   `C:\selenium\selenium-java-4.x.x\`.
   After extraction you will have:
   - `selenium-java-4.x.x.jar`
   - a `lib\` sub-folder containing all dependency JARs.

### 4. (ChromeDriver — usually automatic)
From **Selenium 4.6+**, **Selenium Manager** is built in and **automatically downloads the
matching ChromeDriver** at run time. So no manual driver download and no
`System.setProperty("webdriver.chrome.driver", ...)` line is required.

> *Manual fallback (only if the lab blocks Selenium Manager):* download ChromeDriver matching
> your Chrome version from **https://googlechromelabs.github.io/chrome-for-testing/**, unzip to
> `C:\selenium\drivers\chromedriver.exe`, and set it with
> `System.setProperty("webdriver.chrome.driver","C:\\selenium\\drivers\\chromedriver.exe");`

### 5. Verify the download
Open the extracted folder and confirm the main JAR and the `lib\` folder exist. These JARs
are what you will attach to Eclipse in **Q3 (Building the Selenium WebDriver in Eclipse)**.

---

## Alternative (Maven-based install)
If the project is a Maven project, you do not download JARs manually — just add this to
`pom.xml` and Maven fetches everything:
```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.25.0</version>
</dependency>
```

---

### 📸 Screenshot to capture (with your Taxila name + BITS ID visible)
- The Selenium download page **or** the extracted `selenium-java-4.x.x` folder showing the
  main JAR and the `lib\` folder, with the Prayogshala desktop / username visible.

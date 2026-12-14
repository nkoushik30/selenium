# Phase 1: Open fast.com with Selenium in Eclipse

For the separate GeeksforGeeks HashMap scraping exercise, see [Phase 2: webScrapper](../webScrapper/README.md).

This folder is one complete Maven project. Its Java package follows your original `example_selinium.example` code. You need Windows 11, Google Chrome, internet access for the first Maven and ChromeDriver downloads, and JDK 11.

## Tools and versions to prepare first

| Tool | Version for this guide | How to get it |
| --- | --- | --- |
| Windows | Windows 11, x64 | Already on your PC |
| Java Development Kit | JDK 11 (your installed version was `11.0.33.0.3`) | [Download JDK 11](https://adoptium.net/temurin/releases/?version=11), or use your existing JDK 11 |
| Eclipse IDE for Java Developers | 2022-03, Windows x86_64 | [Download Eclipse 2022-03](https://www.eclipse.org/downloads/packages/release/2022-03/r/eclipse-ide-java-developers); Eclipse Neon 3 is too old for JDK 11 |
| Google Chrome | Your installed version was `158.0.8127.109` | [Download Chrome](https://www.google.com/chrome/) only if it is missing; another current Chrome version can also work |
| Maven integration | Included with Eclipse IDE for Java Developers | No separate Maven installation is needed for the Eclipse steps |
| Selenium Java | `4.38.0` | Maven downloads it from the dependency in `pom.xml`; the same snippet is on [MVN Repository](https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java/4.38.0) |
| Maven Compiler Plugin | `3.14.1` | Maven downloads it automatically from `pom.xml` |
| ChromeDriver | Same major version as installed Chrome, for example **158** for Chrome 158 | Selenium Manager downloads it automatically when you first run the program; no manual driver installation is normally needed |

Install or confirm **JDK 11, Eclipse 2022-03, and Chrome** before proceeding to the project and testing steps below. Keep internet access available for Maven and Selenium Manager's first downloads. You do not need to edit the Windows `PATH`.

## 1. Install Java 11

If you already installed JDK 11, keep it. Otherwise download a Windows x64 JDK 11 from [Eclipse Temurin](https://adoptium.net/temurin/releases/?version=11) and install it. The JDK home is the directory **above** `bin`, for example `C:\Program Files\Java\jdk-11.0.33.0.3` or `C:\Program Files\Eclipse Adoptium\jdk-11...`.

To check it, open Command Prompt and run `"C:\Program Files\Java\jdk-11.0.33.0.3\bin\java.exe" -version`, replacing the path with your actual install directory. It must print version 11. Windows `PATH` is not needed if you point Eclipse directly to this directory.

## 2. Install an Eclipse edition that supports Java 11

Eclipse Neon 3 cannot use JDK 11. Download **Eclipse IDE for Java Developers, 2022-03, Windows x86_64** from the [Eclipse 2022-03 package archive](https://www.eclipse.org/downloads/packages/release/2022-03/r/eclipse-ide-java-developers). Extract it and run `eclipse.exe`. Eclipse 2022-03 can itself run on JDK 11. You can keep Neon installed separately.

In Eclipse, choose a workspace and open **Window → Preferences → Java → Installed JREs → Add… → Standard VM → Next**. For **JRE home**, browse to the JDK 11 root folder. Do **not** choose its `bin` folder. Click **Finish**, tick JDK 11, then **Apply and Close**.

## 3. Import this single Maven project

Clone or download the `selenium` repository to your Windows PC. The fast.com project has this layout:

```text
selenium-test/
├── pom.xml
├── README.md
└── src/main/java/example_selinium/example/AppTest.java
```

In Eclipse, choose **File → Import… → Maven → Existing Maven Projects → Next**. Set **Root Directory** to the `selenium/selenium-test` folder, check the detected `pom.xml`, and click **Finish**. Allow Maven to download dependencies. You should see **Maven Dependencies** in Project Explorer.

## 4. Add Selenium using the Maven Repository dependency snippet

The provided `pom.xml` already contains this dependency. To enter or update it yourself, visit [selenium-java 4.38.0 on MVN Repository](https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java/4.38.0), select its **Maven** tab, and copy the `<dependency>...</dependency>` block into the `<dependencies>` section of `pom.xml`:

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.38.0</version>
</dependency>
```

Save `pom.xml`. Right-click the project → **Maven → Update Project…** → select the project → **OK**. Maven downloads the JARs; you do not need to add JARs manually under Java Build Path. This dependency has no `<scope>test</scope>` because the Java program is in `src/main/java`.

The `pom.xml` also specifies Java 11 with `<maven.compiler.release>11</maven.compiler.release>`. After updating Maven, Project Explorer should show a Java 11 JRE System Library. If it still shows `J2SE-1.5`, right-click the project → **Properties → Java Build Path → Libraries**, edit **JRE System Library** to the installed JDK 11, and update the Maven project again.

## 5. Run the Java program

Open `src/main/java/example_selinium/example/AppTest.java`. It uses your `AppTest` class and `driver.get("https://fast.com/")` call. Right-click the file → **Run As → Java Application**. Chrome should open fast.com; after the speed value appears, Eclipse Console prints the URL and speed, and the browser closes.

If Eclipse starts the program with Java 8, open **Run → Run Configurations… → Java Application → AppTest → JRE**, choose the installed JDK 11, then **Apply → Run**. The first Console line should point to a `jdk-11...\bin\javaw.exe` file, not `jdk1.8...`.

## 6. Driver and JRE troubleshooting

- **`UnsupportedClassVersionError`, class version 55 versus 52:** The run configuration is still using Java 8. Select JDK 11 in the run configuration and the project JRE System Library.
- **“Target is not a JDK root. System library was not found”:** If the selected folder contains `bin\java.exe` and `jmods`, you are probably using Eclipse Neon. Open the project in Eclipse 2022-03. If those files are missing, select the actual JDK installation root.
- **`NoSuchDriverException` / driver version cannot be discovered:** Confirm the Eclipse error says Selenium 4.38.0, not 4.10.0. Save `pom.xml`, run **Maven → Update Project**, and check internet access. Selenium Manager normally gets the driver automatically.
- **ChromeDriver only supports Chrome 144 but Chrome is 158:** Remove any active `System.setProperty("webdriver.chrome.driver", ...)` line pointing to the old executable. If you must use a manual driver, get one for the **same major Chrome version** and uncomment the optional line in `AppTest.java`, setting its path to the matching `chromedriver.exe`.
- **The speed result times out:** fast.com may be blocked or slow on your network. Check that the page itself loads in Chrome. You can still confirm that Selenium opened it from the `Opened:` Console line.
- **`org.openqa.selenium` imports are red or Maven Dependencies are missing:** Save this folder's `pom.xml`, right-click **selenium-test → Maven → Update Project…**, and check Eclipse's **Problems** view for download errors. Make sure Maven is not in Offline mode and your internet connection reaches Maven Central.
- **Chrome opens but closes immediately:** This is the program's normal behavior after printing the result. Read the Eclipse Console. To inspect the page longer, pause in the debugger before the `finally` block; keep one `driver.quit()` call.
- **The selector `speed-value` cannot be found:** Confirm `https://fast.com/` loads in Chrome. If the site's markup changed, inspect the speed number in Chrome DevTools and update `By.id("speed-value")` in `AppTest.java`.

The Java file contains comments next to the optional ChromeDriver path and the single `driver.quit()` call. Driver logs and SLF4J messages are usually informational; use the exception text to diagnose a failed run.

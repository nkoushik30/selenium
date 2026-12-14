# webScrapper: extract a HashMap paragraph

This Maven project uses Selenium to open the [GeeksforGeeks HashMap in Java article](https://www.geeksforgeeks.org/java/java-util-hashmap-in-java-with-examples/). It waits for a paragraph containing “HashMap,” prints that paragraph and its source URL to the Eclipse Console, then closes Chrome. The Java entry point is `src/main/java/example_selinium/webscrapper/HashMapScraper.java`.

## Install these tools first

| Tool | Version used here | Installation |
| --- | --- | --- |
| Windows | 11, x64 | Already on your PC |
| JDK | Java 11; your installed build was `11.0.33.0.3` | [JDK 11 download](https://adoptium.net/temurin/releases/?version=11), or use the JDK 11 already installed |
| Eclipse IDE for Java Developers | 2022-03, Windows x86_64 | [Eclipse 2022-03 archive](https://www.eclipse.org/downloads/packages/release/2022-03/r/eclipse-ide-java-developers); Neon 3 does not support Java 11 |
| Google Chrome | Your earlier version was `158.0.8127.109`; another current Chrome version is fine | [Chrome download](https://www.google.com/chrome/) if needed |
| Maven | Eclipse Maven integration | Included in the Eclipse Java Developers package |
| Selenium Java | `4.38.0` | Maven downloads it from `pom.xml` |
| Maven Compiler Plugin | `3.14.1` | Maven downloads it from `pom.xml` |
| ChromeDriver | Same **major** version as your Chrome, such as 158 for Chrome 158 | Selenium Manager downloads it automatically on the first run |

Keep internet access available for the first Maven and ChromeDriver downloads and for the GeeksforGeeks page. No Windows `PATH` change or manual Selenium JAR installation is needed.

## Set up Java 11 in Eclipse

1. Install JDK 11, then confirm its folder contains `bin\java.exe` and `jmods`. The **JDK root** is the folder above `bin`, for example `C:\Program Files\Java\jdk-11.0.33.0.3`.
2. Install Eclipse 2022-03 for Java Developers. Eclipse Neon 3 reports “System library was not found” when pointed at Java 11 because it predates Java 11.
3. Open **Window → Preferences → Java → Installed JREs → Add… → Standard VM → Next**. Select the JDK root, click **Finish**, select its checkbox, then **Apply and Close**.
4. If you already had a run configuration for this project, open **Run → Run Configurations… → Java Application → HashMapScraper → JRE** and select that JDK 11. The Console's first line should show `jdk-11...\bin\javaw.exe` rather than `jdk1.8...`.

## Import this project and its Maven dependency

The repository has two Maven projects. In Eclipse, choose **File → Import… → Maven → Existing Maven Projects → Next**. Set **Root Directory** to the downloaded `selenium/webScrapper` folder, select **only** this folder's `pom.xml`, and click **Finish**. Keep its structure together:

```text
webScrapper/
├── README.md
├── pom.xml
└── src/main/java/example_selinium/webscrapper/HashMapScraper.java
```

The Selenium dependency is already in `pom.xml`. If you want to enter it manually, open [selenium-java 4.38.0 on MVN Repository](https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java/4.38.0), select **Maven**, and put this block inside `<dependencies>`:

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.38.0</version>
</dependency>
```

Save the file, then right-click **webScrapper → Maven → Update Project… → OK**. Maven downloads the libraries. The `pom.xml` sets Java 11 with `<maven.compiler.release>11</maven.compiler.release>`. If Eclipse still displays `J2SE-1.5`, open **Project → Properties → Java Build Path → Libraries** and select the installed JDK 11 for **JRE System Library**, then update the Maven project again.

## Run and check the result

Open `src/main/java/example_selinium/webscrapper/HashMapScraper.java`. Right-click the file → **Run As → Java Application**. Chrome opens the article. The Console should print `Page:`, `Source:`, and `What is a HashMap?`, followed by at least one paragraph of article text. The program closes Chrome once in a `finally` block.

The code looks for paragraphs within `article` or `main`, then falls back to all paragraphs. It accepts text of at least 100 characters containing “hashmap.” The explicit wait allows the page up to 45 seconds to load. GeeksforGeeks may change its page layout, so this selector may need adjustment later.

## Fix common errors

| What you see | What to do |
| --- | --- |
| `UnsupportedClassVersionError`, class file 55 versus 52 | Eclipse is launching Java 8. Set JDK 11 in **Installed JREs**, the project **JRE System Library**, and **Run Configurations → JRE**. |
| “Target is not a JDK root” | Select the folder **above** `bin`, containing `bin\java.exe` and `jmods`. If it still says “System library was not found” in Eclipse Neon 3, use Eclipse 2022-03. |
| `org.openqa.selenium` imports are red or Maven Dependencies are missing | Save `pom.xml`, right-click the `webScrapper` project → **Maven → Update Project…**. Check internet access and Eclipse's **Problems** view for Maven download errors. |
| Error still reports Selenium `4.10.0` | Eclipse is using the old dependency. Confirm `4.38.0` in **this** `pom.xml` and update this Maven project. Remove manually added old Selenium JARs if present. |
| `NoSuchDriverException` / ChromeDriver cannot be discovered | Keep the hardcoded driver property commented out; check internet access and installed Chrome. Selenium Manager should find a matching driver. If downloads are blocked, install a ChromeDriver matching Chrome's major version, then uncomment the optional path in the Java file and point it to the real `chromedriver.exe`. |
| ChromeDriver supports 144 but Chrome is 158 | A stale driver path is active. Remove it, or replace that executable with a ChromeDriver for major version 158. |
| Browser opens but no paragraph appears before the timeout | Open the article URL manually in Chrome. Check for a network block, consent page, or changed layout. Inspect paragraph elements in Chrome DevTools; update the CSS selector in `findHashMapParagraph` if needed. |
| Driver log or SLF4J warning | These messages alone do not stop the scraper. Read the exception that follows, if any. |

This example retrieves one paragraph for learning. GeeksforGeeks owns the article text; include the printed source URL when using it.

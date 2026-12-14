# Selenium examples

This repository contains two separate Maven projects. Import the folder for the example you want to run into Eclipse:

```text
selenium/
├── README.md                         # This overview
├── selenium-test/
│   ├── README.md                     # Setup and fast.com instructions
│   ├── pom.xml
│   └── src/main/java/example_selinium/example/AppTest.java
└── webScrapper/
    ├── README.md                     # Setup and HashMap explanation scraping instructions from GFG
    ├── pom.xml
    └── src/main/java/example_selinium/webscrapper/HashMapScraper.java
```

- [selenium-test](selenium-test/README.md): open fast.com and print the speed result.
- [webScrapper](webScrapper/README.md): retrieve a paragraph about HashMap from GeeksforGeeks.

Each folder has its own `pom.xml` and `src` directory. Start with the setup steps in the relevant guide.

package com.stqa.buggy.base;

import com.stqa.buggy.pages.HomePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Comparator;
import java.util.Properties;
import java.util.stream.Stream;

public abstract class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    protected static final Properties CONFIG = loadConfig();

    protected WebDriver driver;
    protected HomePage homePage;

    static {
        resolveCachedChromeDriver();
    }

    private static void resolveCachedChromeDriver() {
        if (System.getProperty("webdriver.chrome.driver") != null) return;
        Path cache = Paths.get(System.getProperty("user.home"), ".cache", "selenium", "chromedriver");
        if (!Files.isDirectory(cache)) return;
        String majorPrefix = detectChromeMajorPrefix();
        try (Stream<Path> walk = Files.walk(cache, 4)) {
            walk.filter(p -> p.getFileName().toString().equals("chromedriver") && Files.isExecutable(p))
                .filter(p -> majorPrefix == null || p.getParent().getFileName().toString().startsWith(majorPrefix))
                .max(Comparator.comparing(p -> p.getParent().getFileName().toString(), BaseTest::compareVersions))
                .ifPresent(p -> System.setProperty("webdriver.chrome.driver", p.toAbsolutePath().toString()));
        } catch (Exception ignored) {
        }
    }

    private static String detectChromeMajorPrefix() {
        Path chrome = Paths.get("/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");
        if (!Files.isExecutable(chrome)) return null;
        try {
            Process proc = new ProcessBuilder(chrome.toString(), "--version").start();
            String out = new String(proc.getInputStream().readAllBytes()).trim();
            if (proc.waitFor() == 0) {
                for (String token : out.split("\\s+")) {
                    if (token.matches("\\d+\\..*")) {
                        return token.substring(0, token.indexOf('.') + 1);
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static int compareVersions(String a, String b) {
        String[] pa = a.split("\\.");
        String[] pb = b.split("\\.");
        for (int i = 0; i < Math.max(pa.length, pb.length); i++) {
            int va = i < pa.length && pa[i].matches("\\d+") ? Integer.parseInt(pa[i]) : 0;
            int vb = i < pb.length && pb[i].matches("\\d+") ? Integer.parseInt(pb[i]) : 0;
            if (va != vb) return Integer.compare(va, vb);
        }
        return 0;
    }

    private static Properties loadConfig() {
        Properties props = new Properties();
        try (InputStream is = BaseTest.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) props.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
        return props;
    }

    public static String cfg(String key) {
        String sys = System.getProperty(key);
        return (sys != null && !sys.isBlank()) ? sys.trim() : CONFIG.getProperty(key);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeClass(alwaysRun = true)
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(cfg("headless"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,900");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(cfg("implicit.wait"))));
        DRIVER.set(driver);
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver.manage().deleteAllCookies();
        if (driver.getCurrentUrl().startsWith("http")) {
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        }
        homePage = new HomePage(driver).open(cfg("base.url"));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}

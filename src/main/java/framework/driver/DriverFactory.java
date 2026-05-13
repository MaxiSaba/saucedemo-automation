package framework.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

public class DriverFactory {

    public static WebDriver createDriver(String browser) {
        return switch (browser.toLowerCase()) {
            case "firefox" -> createFirefoxDriver();
            default -> createChromeDriver();
        };
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        // Busca el binario de Firefox: instalacion estandar o Playwright-managed
        findFirefoxBinary().ifPresent(options::setBinary);

        return new FirefoxDriver(options);
    }

    private static Optional<Path> findFirefoxBinary() {
        // Ubicaciones estandar de Firefox en Windows
        String[] standardPaths = {
            "C:\\Program Files\\Mozilla Firefox\\firefox.exe",
            "C:\\Program Files (x86)\\Mozilla Firefox\\firefox.exe"
        };
        for (String path : standardPaths) {
            Path p = Paths.get(path);
            if (Files.exists(p)) return Optional.of(p);
        }

        // Firefox gestionado por Playwright (ms-playwright/firefox-XXXX/firefox/firefox.exe)
        Path playwrightBase = Paths.get(System.getProperty("user.home"),
                "AppData", "Local", "ms-playwright");
        if (Files.exists(playwrightBase)) {
            try {
                return Files.walk(playwrightBase, 3)
                        .filter(p -> p.getFileName().toString().equalsIgnoreCase("firefox.exe"))
                        .max(Path::compareTo); // toma la version mas reciente
            } catch (IOException ignored) {}
        }

        return Optional.empty(); // FirefoxDriver usara la variable PATH
    }
}

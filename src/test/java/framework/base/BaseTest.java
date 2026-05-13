package framework.base;

import framework.driver.DriverFactory;
import framework.extensions.ScreenshotExtension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.stream.Stream;

@ExtendWith(ScreenshotExtension.class)
public abstract class BaseTest {

    // ThreadLocal permite ejecucion segura en paralelo
    private static final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    protected WebDriver driver;

    protected void initDriver(String browser) {
        driver = DriverFactory.createDriver(browser);
        driverHolder.set(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    // Accedido por ScreenshotExtension para capturar pantalla al fallar
    public static WebDriver getCurrentDriver() {
        return driverHolder.get();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
            driverHolder.remove();
        }
    }

    // Fuente de browsers para @ParameterizedTest — todos los tests heredan esto
    protected static Stream<String> browsers() {
        return Stream.of("chrome", "firefox");
    }
}

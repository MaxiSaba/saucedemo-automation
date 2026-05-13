package framework.extensions;

import framework.base.BaseTest;
import framework.utils.ScreenshotUtil;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;

// AfterTestExecutionCallback se ejecuta ANTES de @AfterEach,
// garantizando que el driver sigue activo al tomar el screenshot.
public class ScreenshotExtension implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context) {
        boolean testFailed = context.getExecutionException().isPresent();
        if (!testFailed) return;

        WebDriver driver = BaseTest.getCurrentDriver();
        if (driver != null) {
            String testName = context.getDisplayName();
            System.out.println(">>> [FALLA] Capturando screenshot para: " + testName);
            ScreenshotUtil.capture(driver, testName);
        }
    }
}

package tests;

import framework.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.LoginPage;
import pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Login Tests - SauceDemo")
public class LoginTest extends BaseTest {

    // -------------------------------------------------------------------------
    // TC-L01: Login exitoso con credenciales validas
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-L01: Login exitoso con credenciales validas")
    void testSuccessfulLogin(String browser) {
        initDriver(browser);
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(productsPage.isLoaded(), "La pagina de productos debe estar visible");
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "La URL debe contener 'inventory'. URL actual: " + driver.getCurrentUrl());
        assertEquals("Products", productsPage.getPageTitle(),
                "El titulo de la pagina debe ser 'Products'");
    }

    // -------------------------------------------------------------------------
    // TC-L02: Login fallido con contrasena incorrecta
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-L02: Login fallido con contrasena incorrecta")
    void testLoginWithInvalidPassword(String browser) {
        initDriver(browser);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "wrong_password");

        assertTrue(loginPage.isErrorDisplayed(), "Debe mostrarse mensaje de error");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("Username and password do not match"),
                "Mensaje de error incorrecto. Actual: " + errorMsg);
    }

    // -------------------------------------------------------------------------
    // TC-L03: Login con usuario bloqueado (locked_out_user)
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-L03: Login con usuario bloqueado")
    void testLoginWithLockedUser(String browser) {
        initDriver(browser);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");

        assertTrue(loginPage.isErrorDisplayed(), "Debe mostrarse mensaje de error para usuario bloqueado");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("locked out"),
                "El mensaje debe indicar que el usuario esta bloqueado. Actual: " + errorMsg);
    }

    // -------------------------------------------------------------------------
    // TC-L04: Login con campos vacios
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-L04: Login con campos vacios")
    void testLoginWithEmptyFields(String browser) {
        initDriver(browser);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.clickLogin();

        assertTrue(loginPage.isErrorDisplayed(), "Debe mostrarse mensaje de error para campos vacios");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("Username is required"),
                "Debe requerir nombre de usuario. Actual: " + errorMsg);
    }
}

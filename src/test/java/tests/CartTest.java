package tests;

import framework.base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Cart Tests - SauceDemo")
public class CartTest extends BaseTest {

    private void loginAsStandardUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    // -------------------------------------------------------------------------
    // TC-C01: Agregar un producto al carrito
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-C01: Agregar un producto al carrito")
    void testAddSingleProductToCart(String browser) {
        initDriver(browser);
        loginAsStandardUser();

        ProductsPage productsPage = new ProductsPage(driver);
        assertTrue(productsPage.isLoaded(), "La pagina de productos debe estar cargada");

        productsPage.addProductToCartByName("Sauce Labs Backpack");

        assertEquals(1, productsPage.getCartItemCount(),
                "El badge del carrito debe mostrar 1");

        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isLoaded(), "La pagina del carrito debe cargarse");
        assertEquals(1, cartPage.getCartItemCount(), "El carrito debe tener exactamente 1 item");
        assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"),
                "El producto 'Sauce Labs Backpack' debe estar en el carrito");
    }

    // -------------------------------------------------------------------------
    // TC-C02: Agregar multiples productos al carrito
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-C02: Agregar multiples productos al carrito")
    void testAddMultipleProductsToCart(String browser) {
        initDriver(browser);
        loginAsStandardUser();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCartByName("Sauce Labs Backpack");
        productsPage.addProductToCartByName("Sauce Labs Bike Light");

        assertEquals(2, productsPage.getCartItemCount(),
                "El badge del carrito debe mostrar 2");

        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isLoaded());
        assertEquals(2, cartPage.getCartItemCount(), "El carrito debe tener 2 items");
        assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"), "Backpack debe estar en el carrito");
        assertTrue(cartPage.isItemInCart("Sauce Labs Bike Light"), "Bike Light debe estar en el carrito");
    }

    // -------------------------------------------------------------------------
    // TC-C03: [FALLA INTENCIONAL] El titulo del carrito es "Shopping Cart"
    //
    // INTENCION: El titulo real es "Your Cart". Esta prueba falla a proposito
    // para demostrar la captura automatica de screenshot en caso de fallo.
    // -------------------------------------------------------------------------
    @ParameterizedTest(name = "[{index}] Browser: {0}")
    @MethodSource("browsers")
    @DisplayName("TC-C03: [FALLA INTENCIONAL] Titulo del carrito esperado incorrecto")
    void testCartTitleShouldFailIntentionally(String browser) {
        initDriver(browser);
        loginAsStandardUser();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCartByName("Sauce Labs Backpack");
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isLoaded());

        // ASSERTION INCORRECTA A PROPOSITO: el titulo real es "Your Cart", no "Shopping Cart"
        assertEquals("Shopping Cart", cartPage.getPageTitle(),
                "[INTENCIONAL] Se espera 'Shopping Cart' pero el titulo real es 'Your Cart'. " +
                "Revisar test-output/screenshots/ para ver el screenshot generado.");
    }
}

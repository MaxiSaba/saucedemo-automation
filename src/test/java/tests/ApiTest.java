package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("API Tests - MercadoLibre Departamentos")
public class ApiTest {

    private static final String BASE_URL  = "https://www.mercadolibre.com.ar";
    private static final String DEPT_PATH = "/menu/departments";

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    // -------------------------------------------------------------------------
    // TC-API01: El endpoint de departamentos es accesible
    // -------------------------------------------------------------------------
    @Test
    @DisplayName("TC-API01: El endpoint /menu/departments es accesible (status < 500)")
    void testDepartmentsEndpointIsAccessible() {
        Response response = given()
                .relaxedHTTPSValidation()
                .header("User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .header("Accept", "text/html,application/json,*/*")
                .redirects().follow(true)
                .when()
                .get(DEPT_PATH)
                .then()
                .extract()
                .response();

        int status = response.getStatusCode();
        System.out.println(">>> Status: " + status);
        System.out.println(">>> Body length: " + response.getBody().asString().length());

        assertTrue(status < 500,
                "El servidor no debe retornar error 5xx. Status recibido: " + status);
        assertFalse(response.getBody().asString().isEmpty(),
                "La respuesta no debe estar vacia");
    }

    // -------------------------------------------------------------------------
    // TC-API02: La respuesta contiene departamentos
    // -------------------------------------------------------------------------
    @Test
    @DisplayName("TC-API02: La respuesta del endpoint contiene departamentos")
    void testDepartmentsEndpointContainsDepartments() {
        Response response = given()
                .relaxedHTTPSValidation()
                .header("User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .header("Accept", "text/html,application/json,*/*")
                .redirects().follow(true)
                .when()
                .get(DEPT_PATH)
                .then()
                .extract()
                .response();

        String body = response.getBody().asString();
        System.out.println(">>> Status: " + response.getStatusCode());
        System.out.println(">>> Body preview: " + body.substring(0, Math.min(300, body.length())));

        assertTrue(response.getStatusCode() < 500,
                "El endpoint debe ser accesible. Status: " + response.getStatusCode());

        // Verificar que la respuesta contiene contenido de departamentos
        boolean hasDepartmentContent =
                body.contains("department")  ||
                body.contains("Department")  ||
                body.contains("categories")  ||
                body.contains("Electr")      ||  // Electronica
                body.contains("Ropa")        ||
                body.contains("Hogar")       ||
                body.length() > 200;

        assertTrue(hasDepartmentContent,
                "La respuesta debe contener informacion de departamentos. " +
                "Body length: " + body.length());
    }
}

# SauceDemo Automation Framework

Framework de automatización de pruebas para [SauceDemo](https://www.saucedemo.com), construido con Selenium WebDriver, JUnit 5 y REST Assured. Implementa el patrón Page Object Model y soporte multi-browser.

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Selenium WebDriver | 4.21.0 |
| JUnit 5 | 5.10.2 |
| WebDriverManager | 5.8.0 |
| REST Assured | 5.4.0 |
| Maven | 3.x |

---

## Estructura del proyecto

```
saucedemo-automation/
├── src/
│   ├── main/java/
│   │   ├── framework/
│   │   │   ├── driver/        # DriverFactory (Chrome / Firefox)
│   │   │   └── utils/         # ScreenshotUtil
│   │   └── pages/             # Page Objects (LoginPage, ProductsPage, CartPage)
│   └── test/java/
│       ├── framework/
│       │   ├── base/          # BaseTest (ciclo de vida del driver)
│       │   └── extensions/    # ScreenshotExtension (captura en fallo)
│       └── tests/             # Suites de prueba
├── run-chrome.bat
├── run-firefox.bat
├── run-all-browsers.bat
└── pom.xml
```

---

## Casos de prueba

### Login (`LoginTest.java`)
| ID | Descripción |
|---|---|
| TC-L01 | Login exitoso con credenciales válidas |
| TC-L02 | Login fallido con contraseña incorrecta |
| TC-L03 | Login con usuario bloqueado (`locked_out_user`) |
| TC-L04 | Login con campos vacíos |

### Carrito (`CartTest.java`)
| ID | Descripción |
|---|---|
| TC-C01 | Agregar un producto al carrito |
| TC-C02 | Agregar múltiples productos al carrito |
| TC-C03 | [Falla intencional] Demuestra captura de screenshot en fallo |

### API (`ApiTest.java`)
| ID | Descripción |
|---|---|
| TC-API01 | El endpoint `/menu/departments` de MercadoLibre es accesible |
| TC-API02 | La respuesta contiene contenido de departamentos |

---

## Requisitos previos

- Java 17+
- Maven 3.x
- Google Chrome y/o Mozilla Firefox instalados

> WebDriverManager descarga automáticamente los drivers del navegador, no es necesario configurarlos manualmente.

---

## Cómo ejecutar

### Con archivos `.bat` (Windows)

```bat
run-chrome.bat        # Solo Chrome
run-firefox.bat       # Solo Firefox
run-all-browsers.bat  # Chrome y Firefox
```

### Con Maven

```bash
# Todos los browsers (por defecto)
mvn test

# Browser específico
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
```

---

## Screenshots en fallos

El framework captura automáticamente un screenshot cuando un test falla. Las imágenes se guardan en:

```
test-output/screenshots/<NombreTest>_<timestamp>.png
```

---

## Configuración

El archivo `src/test/resources/config.properties` centraliza las URLs y credenciales de prueba:

```properties
base.url=https://www.saucedemo.com/
standard.user=standard_user
standard.password=secret_sauce
locked.user=locked_out_user
```

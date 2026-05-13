# Casos de Prueba — SauceDemo

**Sitio bajo prueba:** https://www.saucedemo.com/  
**Fecha:** 2026-05-12  
**Autor:** Maximiliano Sabalichi  

---

## 1. Funcionalidad: Inicio de Sesión

### TC-L01: Login exitoso con credenciales válidas
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: `standard_user` / Contraseña: `secret_sauce` |
| **Pasos**   | 1. Abrir https://www.saucedemo.com/ <br> 2. Ingresar usuario y contraseña válidos <br> 3. Click en "Login" |
| **Resultado esperado** | Redirección a `/inventory.html`. Título de página = "Products". |
| **Estado**  | Automatizado |

---

### TC-L02: Login fallido con contraseña incorrecta
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: `standard_user` / Contraseña: `wrong_password` |
| **Pasos**   | 1. Abrir la página <br> 2. Ingresar usuario válido y contraseña incorrecta <br> 3. Click en "Login" |
| **Resultado esperado** | Se muestra mensaje de error: _"Username and password do not match any user in this service"_ |
| **Estado**  | Automatizado |

---

### TC-L03: Login con usuario bloqueado
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: `locked_out_user` / Contraseña: `secret_sauce` |
| **Pasos**   | 1. Abrir la página <br> 2. Ingresar credenciales del usuario bloqueado <br> 3. Click en "Login" |
| **Resultado esperado** | Se muestra mensaje de error: _"Sorry, this user has been locked out."_ |
| **Estado**  | Automatizado |

---

### TC-L04: Login con campos vacíos
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Ambos campos vacíos |
| **Pasos**   | 1. Abrir la página <br> 2. No ingresar ningún dato <br> 3. Click en "Login" |
| **Resultado esperado** | Se muestra mensaje de error: _"Epic sadface: Username is required"_ |
| **Estado**  | Automatizado |

---

### TC-L05: Login con usuario vacío y contraseña cargada
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: *(vacío)* / Contraseña: `secret_sauce` |
| **Pasos**   | 1. Abrir la página <br> 2. Dejar usuario vacío, ingresar contraseña <br> 3. Click en "Login" |
| **Resultado esperado** | Se muestra mensaje de error: _"Epic sadface: Username is required"_ |
| **Estado**  | Manual |

---

### TC-L06: Login con usuario cargado y contraseña vacía
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: `standard_user` / Contraseña: *(vacía)* |
| **Pasos**   | 1. Abrir la página <br> 2. Ingresar usuario, dejar contraseña vacía <br> 3. Click en "Login" |
| **Resultado esperado** | Se muestra mensaje de error: _"Epic sadface: Password is required"_ |
| **Estado**  | Manual |

---

### TC-L07: Login con credenciales de usuario con problema de performance
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | El usuario navega a la página principal |
| **Datos**   | Usuario: `performance_glitch_user` / Contraseña: `secret_sauce` |
| **Pasos**   | 1. Abrir la página <br> 2. Ingresar credenciales <br> 3. Click en "Login" |
| **Resultado esperado** | Login exitoso pero con demora notable. Redirige a `/inventory.html`. |
| **Estado**  | Manual |

---

## 2. Funcionalidad: Agregar Productos al Carrito

### TC-C01: Agregar un producto al carrito
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario logueado como `standard_user` |
| **Pasos**   | 1. Click en "Add to cart" del producto "Sauce Labs Backpack" |
| **Resultado esperado** | Badge del carrito muestra `1`. El producto aparece en `/cart.html`. |
| **Estado**  | Automatizado |

---

### TC-C02: Agregar múltiples productos al carrito
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario logueado como `standard_user` |
| **Pasos**   | 1. Click "Add to cart" en "Sauce Labs Backpack" <br> 2. Click "Add to cart" en "Sauce Labs Bike Light" |
| **Resultado esperado** | Badge muestra `2`. Ambos productos aparecen en el carrito. |
| **Estado**  | Automatizado |

---

### TC-C03: [FALLA INTENCIONAL] Verificar título incorrecto del carrito
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario logueado, producto agregado al carrito |
| **Pasos**   | 1. Agregar un producto <br> 2. Navegar al carrito <br> 3. Verificar título |
| **Resultado esperado (INCORRECTO A PROPÓSITO)** | El test espera "Shopping Cart" cuando el título real es "Your Cart". **Falla intencionalmente.** |
| **Estado**  | Automatizado — FALLA INTENCIONAL |

---

### TC-C04: El carrito está vacío al iniciar sesión
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario recién logueado |
| **Pasos**   | 1. Hacer login <br> 2. Verificar el badge del carrito |
| **Resultado esperado** | No se muestra badge de carrito (está vacío). |
| **Estado**  | Manual |

---

### TC-C05: Eliminar un producto del carrito
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario logueado con 1 producto en el carrito |
| **Pasos**   | 1. Ir al carrito <br> 2. Click en "Remove" sobre el producto |
| **Resultado esperado** | El carrito queda vacío. El badge desaparece. |
| **Estado**  | Manual |

---

### TC-C06: Verificar persistencia del carrito al navegar entre páginas
| Campo       | Detalle |
|-------------|---------|
| **Precondición** | Usuario logueado con producto en carrito |
| **Pasos**   | 1. Agregar producto <br> 2. Navegar a otra sección <br> 3. Volver al carrito |
| **Resultado esperado** | El producto sigue estando en el carrito. |
| **Estado**  | Manual |

---

## 3. API: MercadoLibre Departamentos

### TC-API01: El endpoint /menu/departments es accesible
| Campo       | Detalle |
|-------------|---------|
| **Endpoint** | `GET https://www.mercadolibre.com.ar/menu/departments` |
| **Resultado esperado** | Status HTTP < 500. Respuesta no vacía. |
| **Estado**  | Automatizado |

---

### TC-API02: La respuesta contiene información de departamentos
| Campo       | Detalle |
|-------------|---------|
| **Endpoint** | `GET https://www.mercadolibre.com.ar/menu/departments` |
| **Resultado esperado** | La respuesta contiene palabras clave de categorías/departamentos. |
| **Estado**  | Automatizado |

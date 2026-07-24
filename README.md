# Sauce Labs

Proyecto de automatización de pruebas móviles desarrollado con 
Appium, Java, Maven y TestNG 
sobre la aplicación nativa Android, Sauce Labs Mobile app.


La solución utiliza el patrón 
/**Page Object Model (POM)
/** para separar la configuración, las clases y los test de pruebas.



## Tecnologías Utilizadas

- Java 17
- Maven
- Appium 
- TestNG 
- UiAutomator2
- Android Studio
- Android SDK
- Appium Inspector


## Estructura del Proyecto


swag-labs-appium/
├── apps/
│   └── Android.SauceLabs.Mobile.Sample.app.apk
├── src/
│   ├── main/java/com.automation/
│   │   ├── config/
│   │   ├── driver/
│   │   └── pages/
│   └── test/java/tests/
│       ├── LoginTest.java
│       ├── ProductsTest.java
│       ├── OrderPriceTest.java
│       └── PurchaseFlowTest.java
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md


## Componentes Principales

### DriverFactory
Responsable de crear e inicializar el driver de Appium con 
todas las capacidades necesarias para la ejecución.

### DriverContext
Permite almacenar y compartir la instancia del driver durante toda
la ejecución de las pruebas.

### BaseTest
Clase base encargada de preparar el entorno antes de cada prueba y
liberar recursos al finalizar.

### BasePage
Contiene métodos reutilizables para interactuar con elementos de la
aplicación, como clics, escritura de texto y esperas explícitas.

### Pages
Representan las distintas pantallas de la aplicación siguiendo el
patrón Page Object Model.

### Tests
Contienen los casos de prueba automatizados que validan el comportamiento
de la aplicacion.

- LoginPage : Valida el inicio de sesión con el usuario bloqueado y
comprueba el mensaje de error correspondiente.

- ProductsTest : Realiza un login exitoso, agrega el primer producto
al carrito y valida que aparezca correctamente.

- OrderPriceTest : Ordena los productos por precio de mayor a menor
y verifica que el primer precio sea superior al último.

- CheckoutPage : Ejecuta el flujo completo de compra, desde el inicio
de sesión hasta la confirmación final del pedido.

## Objetivo

Construir un framework de automatización Android organizado, mantenible 
y reutilizable, que permita validar los principales flujos funcionales
de la aplicación Swag Labs Mobile.


## Estado Actual

Proyecto en construcción. Actualmente incluye la configuración inicial
del framework, manejo centralizado del driver y estructura base para
implementar Page Object Model y Test.

## Ejecución

- Antes de ejecutar las pruebas se debe:

1. inicializar appium en terminal ( CMD -> appium )
2. Iniciar el emulador desde Android Studio.
3. Verificar que el dispositivo aparezca conectado con:

- adb devices

4. Iniciar el appium inspector:

- configurar capabilities.

5. Ejecutar la suite desde IntelliJ utilizando la configuración:

Sauce Labs.

## Autor

German Valdivia
Analista QA automatizador

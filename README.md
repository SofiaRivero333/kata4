# Kata 4: cliente HTTP de Fibonacci

Autora: Sofía Rivero Perea

## 1. Objetivo de la entrega
He creado un cliente Java que consulta un servicio HTTP local, comprueba el estado de la respuesta y transforma el JSON recibido en un objeto Series. Para ello utilizo un servidor basado en el ejemplo del profesor, que calcula los términos de Fibonacci solicitados.
La versión final corresponde a R3, en la que muestro la serie completa y sus términos pares.

## 2. Cómo compilar y ejecutar
1. Abro el archivo pom.xml en IntelliJ IDEA como proyecto Maven.
2. Configuro JDK 21 o superior y cargo las dependencias con Load Maven Changes.
3. En el panel Maven, abro kata4 / Lifecycle y ejecuto compile.
4. Ejecuto el método main de FibonacciServer.java con el triángulo verde y dejo el servidor en marcha.
5. Ejecuto el método main de Main.java. Si no paso argumentos, el cliente solicita ocho términos y muestra el resultado por consola.

### Servicio y datos de entrada
Puedo ver el JSON en el navegador abriendo [http://localhost:8080/fibonacci?n=8](http://localhost:8080/fibonacci?n=8).
Configuro la URL base en la constante BASE_URL de Main. En el adaptador añado la ruta /fibonacci y el parámetro n, con el que indico cuántos términos quiero consultar.

## 3. Dependencias y versión de JDK
| Tecnología | Uso |
| --- | --- |
| JDK 21 o superior | Compilar y ejecutar el proyecto, configurado para Java 21. Utilizo HttpClient para las peticiones HTTP. |
| Maven | Gestionar la compilación y las dependencias de pom.xml. |
| Javalin 7.2.4 | Arrancar el servidor local y publicar la ruta /fibonacci. |
| Gson 2.15.0 | Generar el array JSON en el servidor e interpretarlo en el cliente. |
| SLF4J Simple 2.0.20 | Mostrar los mensajes de registro del servidor. |
| IntelliJ IDEA | Desarrollar y ejecutar la práctica. |

He utilizado Gson para trabajar con el JSON en ambos lados. En el parser compruebo que la respuesta sea un array de enteros antes de construir la serie.

## 4. Estructura de la entrega y clases principales
He organizado el código en src/main/java, dentro del paquete software.ulpgc.katas. En la raíz están pom.xml, .gitignore y README.md.
| Clase o interfaz | Responsabilidad |
| --- | --- |
| Main | Configura la URL base, solicita la serie y muestra el resultado. |
| architecture.domain.Series | Representa la serie mediante un array de enteros. |
| architecture.ports.FibonacciService | Define el puerto de consulta mediante findSeries(int n). |
| infrastructure.adapters.HttpFibonacciService | Implementa el puerto, envía el GET y comprueba el estado HTTP. |
| infrastructure.adapters.GsonSeriesParser | Interpreta el JSON y construye un objeto Series. |
| FibonacciServer | Arranca el servidor en el puerto 8080 y atiende las peticiones a /fibonacci. |
| architecture.usecases.CalculateFibonacciSeriesUseCase | Calcula los términos de Fibonacci solicitados. |
| infrastructure.adapters.ContextInput | Lee el parámetro n de la petición. |
| infrastructure.adapters.GsonSeriesSerializer | Convierte la serie calculada en el JSON de respuesta. |

### Separación de responsabilidades
Desde Main configuro el adaptador y solicito la serie mediante FibonacciService. He dejado la petición GET y la comprobación del estado HTTP en HttpFibonacciService. Si la respuesta es HTTP 200, paso su contenido a GsonSeriesParser para obtener un objeto Series.
En el método show de Main muestro el resultado y, en R3, filtro los términos pares. El cálculo de Fibonacci lo mantengo en el servidor.

## 5. Vídeo explicativo
[Ver vídeo explicativo](https://youtu.be/QMoI7r1IC9w)
Grabé el vídeo con la primera repetición, disponible en la rama develop.

## 6. Repeticiones de la kata
He rehecho el cliente tres veces, manteniendo el mismo servidor y la misma estructura de consulta HTTP, conversión de JSON y presentación. En cada repetición he cambiado lo que muestro por consola.
| Repetición | Rama | Variación |
| --- | --- | --- |
| R1 | [develop](https://github.com/SofiaRivero333/kata4/tree/develop) | Muestro la serie completa. |
| R2 | [develop_two](https://github.com/SofiaRivero333/kata4/tree/develop_two) | Muestro la serie y la cantidad de términos recibidos. |
| R3 | [develop_three](https://github.com/SofiaRivero333/kata4/tree/develop_three) | Muestro la serie completa y, por separado, sus términos pares. |

He dejado la versión final R3 y la documentación en master.

## 7. Evidencias de verificación y pruebas realizadas
Comprobé que la versión final compilara con JDK 21 y realicé las siguientes pruebas.

### 7.1. Salida del programa en R3
Con el servidor en marcha, consulté GET /fibonacci?n=8 y recibí HTTP 200 con este JSON:

```json
[0, 1, 1, 2, 3, 5, 8, 13]
```

Al ejecutar Main sin argumentos, obtuve:

```text
Serie de Fibonacci: [0, 1, 1, 2, 3, 5, 8, 13]
Términos pares: [0, 2, 8]
```

### 7.2. Serie vacía
Ejecuté Main con el argumento 0. El servidor devolvió un array vacío y el cliente mostró:

```text
Serie de Fibonacci: []
Términos pares: []
```

### 7.3. Petición fuera de rango
Ejecuté Main con el argumento -1. El servidor rechazó la petición y obtuve:

```text
Error: El servicio respondió con HTTP 400.
```

### 7.4. Servicio no disponible
Detuve FibonacciServer y volví a ejecutar Main sin argumentos. El cliente controló el fallo de conexión y mostró:

```text
Error: No se pudo consultar el servicio en http://localhost:8080.
```

### 7.5. Respuesta JSON inválida

En una copia de prueba del servidor sustituí temporalmente result(output.result()) por result("esto no es JSON"). Arranqué esa copia y ejecuté Main. Aunque recibí HTTP 200, el cliente rechazó el contenido de la respuesta:

```text
Error: Respuesta JSON inválida.
```

# Kata 4: Servicio web de Fibonacci con Javalin

Autora: Sofía Rivero Perea

## 1. Objetivo de la entrega

En esta kata he desarrollado un servicio web con Javalin que permite consultar los términos de la serie de Fibonacci mediante peticiones HTTP.

He separado la lógica del cálculo de la recepción de peticiones y la conversión a JSON mediante puertos y adaptadores. También he implementado un cliente Java para consultar el servicio y mostrar los resultados por consola.

## 2. Cómo compilar y ejecutar

1. Clonar o descargar el repositorio y abrirlo en IntelliJ IDEA como proyecto Maven.
2. Configurar JDK 21 o superior y cargar las dependencias con Load Maven Changes.
3. En el panel Maven, seleccionar Lifecycle y ejecutar compile.
4. Ejecutar el método main de FibonacciServer.java y dejar el servidor en funcionamiento.
5. Consultar el servicio desde el navegador o ejecutar Main.java para obtener la serie por consola.

## 3. Dependencias y versión de JDK

| Tecnología | Versión | Uso |
| --- | --- | --- |
| Java | 21 o superior | Compilación y ejecución del proyecto. |
| Maven | - | Gestión de dependencias y compilación. |
| Javalin | 7.2.4 | Creación del servicio web y gestión de peticiones HTTP. |
| Gson | 2.15.0 | Serialización y lectura de JSON. |
| SLF4J Simple | 2.0.20 | Registro de mensajes del servidor. |
| JUnit Jupiter | 5.11.4 | Pruebas automatizadas. |

## 4. Estructura de la entrega y clases principales

He organizado el código en `src/main/java`, dentro del paquete `software.ulpgc.katas`.

| Clase o interfaz | Responsabilidad |
| --- | --- |
| `FibonacciServer` | Arranca el servidor, registra la ruta y prepara las respuestas HTTP. |
| `Series` | Representa la serie mediante un array de enteros. |
| `UseCase` | Define el contrato de ejecución del caso de uso. |
| `Input` | Define cómo obtener los datos de entrada. |
| `Output` | Define la salida del caso de uso. |
| `SeriesSerializer` | Define el contrato de serialización de la serie. |
| `CalculateFibonacciSeriesUseCase` | Valida el rango y calcula Fibonacci. |
| `ContextInput` | Adapta los parámetros de consulta de Javalin. |
| `GsonSeriesSerializer` | Convierte la serie a JSON. |
| `FibonacciService` | Define el puerto de consulta del cliente. |
| `HttpFibonacciService` | Realiza las peticiones HTTP y comprueba su estado. |
| `GsonSeriesParser` | Convierte la respuesta JSON en un objeto Series. |
| `Main` | Ejecuta el cliente y muestra los resultados. |

He mantenido el modelo y el caso de uso independientes de Javalin y Gson. El servidor recibe la petición mediante `ContextInput`, delega el cálculo en `CalculateFibonacciSeriesUseCase` y devuelve el resultado convertido a JSON mediante `GsonSeriesSerializer`.

Las pruebas se encuentran en `src/test/java`, dentro de `CalculateFibonacciSeriesUseCaseTest`.

## 5. Contrato del servicio HTTP

El servidor se ejecuta en `localhost`, en el puerto 8080.

| Método | Ruta | Parámetro |
| --- | --- | --- |
| GET | `/fibonacci` | `n`: número entero entre 0 y 47. |

El parámetro `n` indica la cantidad de términos solicitados. He limitado el rango para evitar valores que no puedan representarse mediante enteros de Java.

### Petición válida

[http://localhost:8080/fibonacci?n=8](http://localhost:8080/fibonacci?n=8)

Estado: HTTP 200.

Tipo de contenido: application/json.

```json
[0, 1, 1, 2, 3, 5, 8, 13]
```

### Petición inválida

[http://localhost:8080/fibonacci?n=-1](http://localhost:8080/fibonacci?n=-1)

Estado: HTTP 400.

En la versión final, los errores también se devuelven en formato JSON.

```json
{
  "error": "n debe estar entre 0 y 47."
}
```

## 6. Repeticiones de la kata

He mantenido el mismo dominio, la ruta HTTP y la separación de responsabilidades. Las variaciones se centran en la validación y la forma de devolver los errores.

| Repetición | Rama | Variación |
| --- | --- | --- |
| R1 | [develop](https://github.com/SofiaRivero333/kata4/tree/develop) | Primera implementación del servicio de Fibonacci y su cliente. |
| R2 | [develop_two_service](https://github.com/SofiaRivero333/kata4/tree/develop_two_service) | Reconstrucción del servicio con mensajes de error diferenciados, validación en el caso de uso y pruebas automatizadas. |
| R3 | [develop_three_service](https://github.com/SofiaRivero333/kata4/tree/develop_three_service) | Respuestas de error en formato JSON. |

La rama `master` contiene la versión final correspondiente a R3.

## 7. Vídeo explicativo

[Ver vídeo explicativo](https://youtu.be/QMoI7r1IC9w)

El vídeo corresponde a la primera repetición, anterior a los cambios introducidos en R2 y R3.

## 8. Evidencias de verificación y pruebas realizadas

He comprobado la compilación de las tres repeticiones con Java 21.

### 8.1. Comprobación del servicio HTTP

| Petición | Estado HTTP | Resultado |
| --- | --- | --- |
| `/fibonacci?n=8` | 200 | [0,1,1,2,3,5,8,13] |
| `/fibonacci?n=0` | 200 | [] |
| `/fibonacci?n=-1` | 400 | n debe estar entre 0 y 47. |
| `/fibonacci?n=48` | 400 | n debe estar entre 0 y 47. |
| `/fibonacci?n=abc` | 400 | n debe ser un entero. |
| `/fibonacci` | 400 | Falta el parámetro n. |

### 8.2. Ejecución del cliente

Con el servidor en funcionamiento, al ejecutar `Main` sin argumentos se obtiene:

```text
Serie de Fibonacci: [0, 1, 1, 2, 3, 5, 8, 13]
Términos pares: [0, 2, 8]
```

### 8.3. Pruebas automatizadas

He incorporado seis pruebas para comprobar el caso de uso sin necesidad de arrancar el servidor:

- Serie vacía.
- Serie de un término.
- Serie de ocho términos.
- Máximo de 47 términos.
- Rechazo de números negativos.
- Rechazo de valores superiores a 47.

Las pruebas se pueden ejecutar desde IntelliJ IDEA o desde Maven, seleccionando Lifecycle y test.

Tanto R2 como R3 superan las seis pruebas.

```text
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```
Error: Respuesta JSON inválida.
```

# AndesRent – Sistema de alquiler de equipos de aventura

Evaluación Integral Final – Programación Orientada a Objetos
## Propósito
Aplicación de consola en Java para gestionar el alquiler de equipos de aventura (bicicletas, carpas y kayaks):
registro de clientes, control de disponibilidad, cálculo de costos con descuentos e IGV, y reportes.
Equivale al caso "productos, clientes y ventas": Equipo = producto, Cliente = cliente, Alquiler = venta.

## Integrantes
- Alejandro Vicente Cori Contreras 
- Natalia Milene Rojas Escudero
- Luigi Alva Sánchez
- Sergio  Enrique Vargas Fernández
- Ronald Yamil Soto Ramirez

## Video de exposición
👉 **[Ver video en YouTube](https://www.youtube.com/watch?v=Pi6T2Osj7Zg)**

## Tecnologías
Java 17+ (probado en 21), consola, colecciones (`ArrayList`, `LinkedHashMap`), `java.time`.

## Instrucciones de ejecución
```bash
mkdir out
javac -encoding UTF-8 -d out $(find src test -name "*.java")
java -Dfile.encoding=UTF-8 -cp out com.andesrent.app.Main
```
Atajos: `./ejecutar.sh` (Linux/macOS) o `ejecutar.bat` (Windows).

Pruebas automáticas (29 verificaciones):
```bash
java -Dfile.encoding=UTF-8 -cp out com.andesrent.Pruebas
```
También puede abrirse como proyecto en IntelliJ / Eclipse / NetBeans y ejecutar `Main`.

## Estructura
```
src/com/andesrent/
├── model/    Persona*, Cliente, ClienteFrecuente, Empleado, Equipo*, Bicicleta, Carpa, Kayak, Alquiler, Tarifable (interfaz)
├── repo/     Repositorio (interfaz) y RepositorioMemoria (BD temporal)
├── service/  AlquilerService (reglas del negocio)
├── util/     Calculadora (Math) y Validador (String)
└── app/      Main (menú de consola)
test/com/andesrent/Pruebas.java   pruebas automáticas
docs/Guion_Exposicion.md           guion del video
```
(* = clase abstracta)

## Cumplimiento de la consigna
| Requisito | Dónde |
|---|---|
| Clases, constructores, métodos | `model/` |
| Estructuras selectivas y repetitivas | `Main` (menú, `switch`, `do-while`), `AlquilerService` |
| Math y String | `Calculadora`, `Validador` |
| Colecciones | `RepositorioMemoria` (Map), listas, búsqueda y ordenamiento con `Comparator` |
| Herencia, clase abstracta, interfaz | `Persona`, `Equipo`, `Tarifable` |
| Encapsulamiento | atributos privados + getters/setters |
| Polimorfismo / sobrescritura | `calcularCosto()`, `getDescuento()`, `getRol()` |
| Persistencia | BD temporal en memoria (aprobada por el docente) mediante la interfaz `Repositorio` |
| Interfaz | Menú de consola |
| Pruebas | `test/Pruebas.java` |

## Reglas del negocio
- Bicicleta: tarifa × días + S/ 8 de kit de seguridad.
- Carpa: recargo de 10 % por cada persona de capacidad sobre 2.
- Kayak: 15 % de descuento desde 3 días.
- Cliente con 3 o más alquileres pasa a **ClienteFrecuente** (10 % de descuento).
- Se aplica IGV de 18 % al total.
- Cada alquiler registra el `Empleado` que atendió.

## Capturas de funcionamiento
_Pegar aquí capturas del menú, de un alquiler y del reporte de ingresos._

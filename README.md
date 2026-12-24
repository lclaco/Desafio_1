# Desafio 1
### Punto de Venta
- 23 Marzo

El modesto almacén|kiosko|tienda XXXXXX dedicado a la venta de XXXXXX (a su preferencia) necesita desarrollar un software para poder registrar los productos que se comercializan y las ventas realizadas. Debido a los pocos recursos con que se cuentan, se evalúa utilizar un computador antiguo en modalidad de consola. Adicionalmente el cliente necesita que se genere un reporte en formato CSV con las ventas del día.

#### Se solicita utilizar:

- Clase java.util.Scanner
- Manejar excepciones
- Github: README.md, .gitignore, commits constantes, opcionalmente tags y branches
- ArrayList o arrays normales
- Generar casos de prueba (cobertura sobre 90%)
- Generar modelo UML de clases

## Ejecución local (JDK 11+)

`javac -encoding UTF-8 -d build puntodeventa/src/puntodeventa/{Producto,LineaDetalle,Venta,PuntoDeVenta}.java`

`java -cp build puntodeventa.PuntoDeVenta`

El prototipo utiliza almacenamiento en memoria. El reporte CSV aparece en el enunciado original, pero no está implementado en esta revisión. Los tests JUnit 5 validan el subtotal, total y atributos.

Prueba de regresión sin dependencias, después de compilar las clases indicadas: `javac -encoding UTF-8 -cp build -d build tests/Smoke.java && java -cp build Smoke`.

# Sistema de pagos de empleados

> Java · POO

**Propósito:** Ejemplo de cálculo de remuneraciones por mes, hora y comisión.

## Funcionamiento general

Crear empleados de ejemplo → calcular importe según modalidad → mostrar listas generales y específicas.

## Conocimientos aplicados

Herencia, constructores, colecciones, validación y cálculo de importes enteros.

## Ejemplo de uso

Pedro: 25 × 50 = 1250; Luis: 1000 + 6000 = 7000. La comisión es un importe fijo, no un porcentaje.

## Descripción y alcance del proyecto

Realicé este programa en Java para representar diferentes tipos de empleados y sus formas de pago: por mes, por hora y por comisión. Utilicé herencia y listas para mostrar los empleados por tipo de pago.

## Ejecutar

Requiere JDK 17 o superior. Desde esta carpeta:

```bash
javac -d target/classes src/main/java/com/mycompany/pagos/*.java
java -cp target/classes com.mycompany.pagos.Pagos
```

[Manual de uso](docs/MANUAL.md). Es un ejemplo académico de consola, no un sistema real de nómina. Los cálculos de totales y las validaciones se añadieron durante la preparación del portafolio.

Autor: Joshua Valverde Arguedas.

## Documentación complementaria

- [Manual de usuario](docs/MANUAL.md)
- [Documentación técnica](docs/DOCUMENTACION_TECNICA.md)
- [Pruebas y limitaciones](docs/PRUEBAS.md)

**Estado de verificación:** Compilación y ejemplos comprobados. No incluye impuestos, deducciones ni nómina real.

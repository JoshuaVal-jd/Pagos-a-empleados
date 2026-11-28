# Documentación técnica — Sistema de pagos de empleados

## Propósito y alcance

Ejemplo de cálculo de remuneraciones por mes, hora y comisión.

## Arquitectura y organización

Empleados define atributos comunes. PagoMes, PagoHora y PagoComision heredan esos atributos y mantienen listas por modalidad. Pagos crea los ejemplos y muestra los resultados. calcularPago devuelve long.

## Flujo de ejecución

Crear empleados de ejemplo → calcular importe según modalidad → mostrar listas generales y específicas.

## Conceptos aplicados

Herencia, constructores, colecciones, validación y cálculo de importes enteros.

## Ejemplo para revisar el comportamiento

Pedro: 25 × 50 = 1250; Luis: 1000 + 6000 = 7000. La comisión es un importe fijo, no un porcentaje.

## Límites y verificación

Compilación y ejemplos comprobados. No incluye impuestos, deducciones ni nómina real.

Para ejecutar el proyecto consulte el [manual](MANUAL.md) y el [README](../README.md).

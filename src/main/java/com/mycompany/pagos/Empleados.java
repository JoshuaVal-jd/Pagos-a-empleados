package com.mycompany.pagos;

// Clase base que conserva los atributos comunes de un empleado.
public class Empleados {
    protected String nombre;
    protected String id;
    protected String departamento;
    protected String fechaIngreso;

    public Empleados(String nombre, String id, String departamento, String fechaIngreso) {
        this.nombre = nombre;
        this.id = id;
        this.departamento = departamento;
        this.fechaIngreso = fechaIngreso;
    }

    public String toString() {
        return "Nombre: " + nombre + ", ID: " + id + ", Departamento: " + departamento + ", Fecha de Ingreso: " + fechaIngreso;
    }
}

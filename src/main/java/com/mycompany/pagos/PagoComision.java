package com.mycompany.pagos;
import java.util.ArrayList;
// Calcula salario base más comisión como importe fijo.
public class PagoComision extends Empleados {
    private int base;
    private int comision;
    private static ArrayList<PagoComision> listaEmpleados = new ArrayList<>();

    public PagoComision(String nombre, String id, String departamento, String fechaIngreso, int base, int comision) {
        super(nombre, id, departamento, fechaIngreso);
        if (base < 0 || comision < 0) throw new IllegalArgumentException("Los valores no pueden ser negativos");
        this.base = base;
        this.comision = comision;
        listaEmpleados.add(this);
    }

    public static String listaEmpleados() {
        String result = "";
        for (PagoComision empleado : listaEmpleados) {
            result += empleado.toString() + "\n";
        }
        return result;
    }

    public long calcularPago() { return (long) base + comision; }

    public String toString() {
        return super.toString() + ", Total del pago: " + calcularPago() + ", Salario Base: " + base + ", Comision: " + comision;
    }
}

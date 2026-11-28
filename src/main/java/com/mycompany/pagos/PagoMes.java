package com.mycompany.pagos;
import java.util.ArrayList;
// Calcula salario mensual por número de meses.
public class PagoMes extends Empleados {
    private int pago;
    private int meses;
    private static ArrayList<PagoMes> listaEmpleados = new ArrayList<>();

    public PagoMes(String nombre, String id, String departamento, String fechaIngreso, int pago, int meses) {
        super(nombre, id, departamento, fechaIngreso);
        if (pago < 0 || meses < 0) throw new IllegalArgumentException("Los valores no pueden ser negativos");
        this.pago = pago;
        this.meses = meses;
        listaEmpleados.add(this);
    }

    public static String listaEmpleados() {
        String result = "";
        for (PagoMes empleado : listaEmpleados) {
            result += empleado.toString() + "\n";
        }
        return result;
    }

    public long calcularPago() { return (long) pago * meses; }

    public String toString() {
        return super.toString() + ", Total del pago: " + calcularPago() + ", Pago Mensual: " + pago;
    }
}

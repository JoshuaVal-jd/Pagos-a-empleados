package com.mycompany.pagos;
import java.util.ArrayList;
// Calcula tarifa por horas trabajadas.
public class PagoHora extends Empleados {
    private int pago;
    private int horas;
    private static ArrayList<PagoHora> listaEmpleados = new ArrayList<>();

    public PagoHora(String nombre, String id, String departamento, String fechaIngreso, int pago, int horas) {
        super(nombre, id, departamento, fechaIngreso);
        if (pago < 0 || horas < 0) throw new IllegalArgumentException("Los valores no pueden ser negativos");
        this.pago = pago;
        this.horas = horas;
        listaEmpleados.add(this);
    }

    public static String listaEmpleados() {
        String result = "";
        for (PagoHora empleado : listaEmpleados) {
            result += empleado.toString() + "\n";
        }
        return result;
    }

    public long calcularPago() { return (long) pago * horas; }

    public String toString() {
        return super.toString() + ", Total del pago: " + calcularPago() + ", Pago por Hora: " + pago + ", Horas Trabajadas: " + horas;
    }
}

package com.mycompany.pagos;

// Punto de entrada con ejemplos de las tres modalidades de remuneración.
public class Pagos {

    public static void main(String[] args) {
        PagoMes emp1 = new PagoMes("Juan", "001", "Ventas", "2020-01-01", 5000, 12);
        PagoMes emp2 = new PagoMes("Maria", "002", "Ventas", "2019-05-01", 4000, 12);

        PagoHora emp3 = new PagoHora("Pedro", "003", "Produccion", "2018-08-01", 25, 50);
        PagoHora emp4 = new PagoHora("Ana", "004", "Produccion", "2021-11-01", 30, 45);

        PagoComision emp5 = new PagoComision("Luis", "005", "Marketing", "2022-03-01", 1000, 6000);

        // Emitir la lista general de empleados
        System.out.println("Lista general de empleados:");
        System.out.println(PagoMes.listaEmpleados());
        System.out.println(PagoHora.listaEmpleados());
        System.out.println(PagoComision.listaEmpleados());

        // Emitir lista de empleados por tipo de pago
        System.out.println("\nEmpleados que se les paga por mes:");
        System.out.println(PagoMes.listaEmpleados());

        System.out.println("\nEmpleados que se les paga por hora:");
        System.out.println(PagoHora.listaEmpleados());

        System.out.println("\nEmpleados que se les paga por comision:");
        System.out.println(PagoComision.listaEmpleados());
    }
}

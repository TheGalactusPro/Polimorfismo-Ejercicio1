package pagos.interfaz;
import pagos.modelo.*;

public class Main {

    public static void main() {

        ProcesadorPago procesador = new ProcesadorPago();

        MetodoPago m1 = new TarjetaCredito("Ana", "TC-01", 3.0);
        MetodoPago m2 = new TransferenciaBancaria("Luis", "TR-10", 1.50);
        MetodoPago m3 = new BilleteraDigital("Mia", "BD-05", 1.2);

        procesador.agregarMetodo(m1);
        procesador.agregarMetodo(m2);
        procesador.agregarMetodo(m3);

        System.out.println("RESUMEN DE PAGOS");
        System.out.println(procesador.generarResumen(100));
        System.out.println("Comisión total: " + procesador.calcularComisionTotal(100));

        MetodoPago menor = procesador.obtenerMetodoMenorComision(100);

        System.out.println("\nMENOR COMISIÓN");

        if (menor != null) {
            System.out.println(menor.mostrarInformacion());
            System.out.println("Comisión: " + menor.calcularComision(100));
        }
    }
}
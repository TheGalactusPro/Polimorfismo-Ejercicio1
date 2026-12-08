package pagos.interfaz;
import pagos.modelo.MetodoPago;
import java.util.ArrayList;

public class ProcesadorPago {
    private ArrayList<MetodoPago> metodos;

    public ProcesadorPago() {
        metodos = new ArrayList<>();
    }

    public void agregarMetodo(MetodoPago metodo) {
        metodos.add(metodo);
    }

    public double calcularComisionTotal(double monto) {
        double total = 0;
        for (MetodoPago metodo : metodos) {
            total += metodo.calcularComision(monto);
        }
        return total;
    }

    public String generarResumen(double monto) {
        String resultado = "";
        for (MetodoPago metodo : metodos) {
            resultado += metodo.mostrarInformacion() + "\n";
            resultado += "Monto: " + monto + "\n";
            resultado += "Comisión: " + metodo.calcularComision(monto) + "\n\n";
        }
        return resultado;
    }

    public MetodoPago obtenerMetodoMenorComision(double monto) {
        if (metodos.isEmpty()) {
            return null;
        }
        MetodoPago menor = metodos.get(0);
        for (MetodoPago metodo : metodos) {
            if (metodo.calcularComision(monto) < menor.calcularComision(monto)) {
                menor = metodo;
            }
        }
        return menor;
    }
}
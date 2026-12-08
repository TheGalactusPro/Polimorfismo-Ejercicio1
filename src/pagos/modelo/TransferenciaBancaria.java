package pagos.modelo;

public class TransferenciaBancaria extends MetodoPago {

    private double tarifaFija;

    public TransferenciaBancaria(String titular, String referencia,
                                 double tarifaFija) {
        super(titular, referencia);
        this.tarifaFija = tarifaFija;
    }

    public double getTarifaFija() {
        return tarifaFija;
    }

    @Override
    public double calcularComision(double monto) {
        return tarifaFija;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " - Transferencia bancaria" + " - Tarifa fija: " + tarifaFija;
    }
}
package pagos.modelo;

public class TarjetaCredito extends MetodoPago {

    private double porcentajeComision;

    public TarjetaCredito(String titular, String referencia,
                          double porcentajeComision) {
        super(titular, referencia);
        this.porcentajeComision = porcentajeComision;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    @Override
    public double calcularComision(double monto) {
        return monto * porcentajeComision / 100;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion()
                + " - Tarjeta de crédito"
                + " - Comisión: " + porcentajeComision + "%";
    }
}
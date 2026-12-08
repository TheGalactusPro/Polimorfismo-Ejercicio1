package pagos.modelo;

public abstract class MetodoPago {
    private String titular;
    private String referencia;

    public MetodoPago(String titular, String referencia) {
        this.titular = titular;
        this.referencia = referencia;
    }

    public String getTitular() {
        return titular;
    }

    public String getReferencia() {
        return referencia;
    }

    public abstract double calcularComision(double monto);

    public String mostrarInformacion() {
        return "Titular: " + titular + " - Ref: " + referencia;
    }
}
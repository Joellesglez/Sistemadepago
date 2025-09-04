public abstract class MetodoPago implements Pagable {
    protected double monto;

    public MetodoPago(double monto) {
        this.monto = monto;
    }

    public double getMonto() {
        return monto;
    }
}
public class Main {
    public static void main(String[] args) {
        PagoTarjeta tarjeta = new PagoTarjeta(120.50);
        PagoEfectivo efectivo = new PagoEfectivo(80);

        tarjeta.procesarPago();
        efectivo.procesarPago();
    }
}
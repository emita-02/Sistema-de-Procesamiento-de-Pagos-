public class PagoTransferencia implements MetodoPago, Verificable{
    private String numeroCuenta;
    private String banco;
    private String titular;

    public PagoTransferencia(String numeroCuenta, String banco, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.banco = banco;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if (numeroCuenta.length() != 10){
            System.out.println("❎Número de cuenta inválido.");
            return false;
        }
        System.out.println("✅Numero de cuenta validado exitosamente.");
        return true;
    }
    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Pago procesado: $"+monto+" - Ref: "+ referencia);
        return true;
    }
    @Override
    public String generarComprobante() {
        return "TRANSFER-" + numeroCuenta + "-TXN";
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println("Identidad verificada: CI " + documento);
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Método de pago seguro");
        return true;
    }
}

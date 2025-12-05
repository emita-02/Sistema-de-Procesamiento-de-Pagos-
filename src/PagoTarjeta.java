import java.time.LocalDate;

public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable{
    private String numeroTarjeta;
    private String cvv;
    private LocalDate fechaExpiracion;
    private String titular;

    public PagoTarjeta(String numeroTarjeta, String cvv, LocalDate fechaExpiracion, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if (cvv.length() != 3){
            System.out.println("❎ CVV inválido.");
        }
        if (fechaExpiracion.isBefore(LocalDate.now())){
            System.out.println("❎ Tarjeta expirada");
        }
        System.out.println("Tarjeta validada exitosamente.");
        return true;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println("✅Identidad verificada: CI "+documento);
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Metodo de pago seguro.");
        return true;
    }
    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Pago procesado: $" + monto + "- Ref: " + referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        String ultimDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        return "TARJETA - XXXX - " + ultimDigitos + " - TXN";
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolucion prcesada: $"+monto);
        System.out.println("Motivo: "+motivo);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }
}

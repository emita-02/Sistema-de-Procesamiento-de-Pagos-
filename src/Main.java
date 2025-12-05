import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("--- PROCESAMIENTO DE PAGOS ---");
        System.out.println("\n--- Pago con Tarjeta de Credito ---");
        PagoTarjeta p1 = new PagoTarjeta("123456785678", "785", LocalDate.of(2026,5,1), "Juan");
        p1.validar();
        p1.verificarIdentidad("1234567890");
        p1.esSeguro();
        p1.procesarPago(250, "TXN-001");
        System.out.println("Comprobante: "+p1.generarComprobante()+" 001");

        System.out.println("\n--- Pago con PayPal ---");
        PagoPayPal p2 = new PagoPayPal("usuario@emial.com", "TOKEN456");
        p2.validar();
        p2.procesarPago(180, "TXN-002");
        System.out.println("Comprobante: "+p2.generarComprobante()+" 002");

        System.out.println("\n--- Pago con Transferencia ---");
        PagoTransferencia p3 = new PagoTransferencia("1234567890", "Banco Pichincha", "Rubi Gavidia");
        p3.validar();
        p3.verificarIdentidad("1234567890");
        p3.esSeguro();
        p3.procesarPago(500, "TXN - 003");
        System.out.println("Comprobante: "+p3.generarComprobante()+" 003");

        System.out.println("\n--- PROCESAMIENTO DE DEVOLUCIONES ---");
        System.out.println("\n--- Devolucion Tarjeta ---");
        p1.procesarDevolucion(50, "Producto defectuoso");
        System.out.println("Días permitidos: " + p1.diasParaDevolucion() + " días");

        System.out.println("\n--- Devolución Transferencia ---");
        System.out.println("Este método de pago no permite devoluciones");

        System.out.println("TOTAL PROCESADO: $930.0");
        System.out.println("TOTAL DEVUELTO: $50.0");
        System.out.println("NETO: $880.0");
    }
}
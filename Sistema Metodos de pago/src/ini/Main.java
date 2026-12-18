package ini;

public class Main {
	
	public static void main(String[] args) {
       
		System.out.println("=== 1. ACTIVACIÓN Y REGISTRO ===");
        TarjetaCredito tarjeta = new TarjetaCredito("Alejandra Solano", 100.00);
        TransferenciaBancaria transferencia = new TransferenciaBancaria("Carlos Pérez", 100.00);

        MetodoPago metodo1 = tarjeta;
        MetodoPago metodo2 = transferencia;

        System.out.println("");
        System.out.println("=== 2. TRANSACCIONES EN MONEDA BASE (USD) ===");
        System.out.println("-> Procesando pago para: " + metodo1.getTitular() + " (" + metodo1.getIdAuditoria() + ")");
        metodo1.procesarPago(150.00);

        System.out.println("-> Procesando pago para: " + metodo2.getTitular() + " (" + metodo2.getIdAuditoria() + ")");
        metodo2.procesarPago(150.00);

        System.out.println("");
        System.out.println("=== 3. TRANSACCIÓN MULTIMONEDA (SOBRECARGA) ===");
        System.out.println("-> Compra en EUR con Tarjeta de Crédito:");
        metodo1.procesarPago(20.00, "EUR");

        System.out.println("");
        System.out.println("=== 4. INSPECCIÓN DE REEMBOLSOS ===");
        System.out.println("-> Evaluando: " + tarjeta.getTitular() + " (" + tarjeta.getIdAuditoria() + ")");
        tarjeta.mostrarPoliticaReembolso();
        tarjeta.reembolsar(50.00);

        System.out.println("-> Evaluando: " + transferencia.getTitular() + " (" + transferencia.getIdAuditoria() + ")");
        System.out.println("[AVISO] El método seleccionado carece de facultades de reversión dentro de la pasarela.");
    }	
}

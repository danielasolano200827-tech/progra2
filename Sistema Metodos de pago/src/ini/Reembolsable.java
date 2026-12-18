package ini;

public interface Reembolsable {

	boolean reembolsar (double monto);
		
	public default void mostrarPoliticaReembolso () {
		System.out.println("[POLÍTICA] Ventana operativa estándar de 30 días calendario para devoluciones.");
	}
	
}

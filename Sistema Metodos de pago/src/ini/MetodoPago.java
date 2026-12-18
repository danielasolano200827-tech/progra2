package ini;

public abstract class MetodoPago {
	
	protected String titular ;
	protected double saldoDisponible; 
	protected String idAuditoria;
	public static int totalMetodosCreados;
	
	static {
		totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
	}
	{
		totalMetodosCreados = totalMetodosCreados + 1;
        this.idAuditoria = "AUD-000000A" + totalMetodosCreados;
        System.out.println("[AUDITORÍA INSTANCIA] Correlativo global: " + totalMetodosCreados + " | ID asignado: " + this.idAuditoria);
	}

	public MetodoPago(String titular, double saldoDisponible) {
		this.titular = titular;
		this.saldoDisponible = saldoDisponible;
	}
	
	public abstract boolean procesarPago (double monto);
	
	public boolean procesarPago (double monto, String moneda) {
		double tasa = 1.0;

        if (moneda.equals("EUR")) {
            tasa = 1.10;
        } else if (moneda.equals("MXN")) {
            tasa = 0.055;
        } else {
            tasa = 1.0;
        } 
        
        double montoConvertido = monto * tasa;
        System.out.println("[CONVERSIÓN] " + monto + " " + moneda + " * " + tasa + " = " + montoConvertido + " USD");
        return this.procesarPago(montoConvertido);
    }
	

	public String getTitular() {
		return titular;
	}

	public double getSaldoDisponible() {
		return saldoDisponible;
	}

	public String getIdAuditoria() {
		return idAuditoria;
	}
	
}

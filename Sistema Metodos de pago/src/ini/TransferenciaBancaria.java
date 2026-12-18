package ini;

public class TransferenciaBancaria extends MetodoPago {
	
	static double COMISION_FIJA = 1.50;
	
	public TransferenciaBancaria(String titular, double saldoDisponible) {
		super(titular, saldoDisponible);
	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
            System.out.println("[RECHAZADO - Transferencia] Monto inválido (" + monto + " USD). Debe ser mayor a 0.00.");
            return false;
        }
        double costoTotal = monto + COMISION_FIJA;
        if (this.saldoDisponible >= costoTotal) {
            this.saldoDisponible = this.saldoDisponible - costoTotal;
            System.out.println("[APROBADO - Transferencia] Monto nominal: " + monto + " USD + Comisión fija: " + COMISION_FIJA + " USD = Total debitado: " + costoTotal + " USD | Nuevo saldo: " + this.saldoDisponible + " USD");
            return true;
        } else {
            System.out.println("[RECHAZADO - Transferencia] Fondos insuficientes. Requiere " + costoTotal + " USD (incluye comisión de " + COMISION_FIJA + ") | Disponible: " + this.saldoDisponible + " USD");
            return false;
        }
	}

	
}

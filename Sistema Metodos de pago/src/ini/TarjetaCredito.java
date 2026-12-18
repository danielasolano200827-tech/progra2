package ini;

public class TarjetaCredito extends MetodoPago implements Reembolsable {
	

	private double limiteCredito;
	
	public TarjetaCredito(String titular, double saldoDisponible) {
		super(titular, saldoDisponible);	
	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
            System.out.println("[RECHAZADO - TarjetaCredito] Monto inválido (" + monto + " USD). Debe ser mayor a 0.00.");
            return false;
        }
        double capacidadTotal = this.saldoDisponible + this.limiteCredito;
        if (monto <= capacidadTotal) {
            this.saldoDisponible = this.saldoDisponible - monto;
            System.out.println("[APROBADO - TarjetaCredito] Cargo de " + monto + " USD realizado. Balance restante: " + this.saldoDisponible + " USD");
            return true;
        } else {
            System.out.println("[RECHAZADO - TarjetaCredito] Límite superado. Capacidad total: " + capacidadTotal + " USD | Intento: " + monto + " USD");
            return false;
        }
	}

	@Override
	public boolean reembolsar(double monto) {
		if (monto <= 0) {
            System.out.println("[REEMBOLSO RECHAZADO] El monto a restituir debe ser positivo.");
            return false;
        }
        this.saldoDisponible = this.saldoDisponible + monto;
        System.out.println("[COMPROBANTE REINTEGRO] Reembolso de " + monto + " USD aplicado a " + this.titular + " (" + this.idAuditoria + "). Nuevo saldo: " + this.saldoDisponible + " USD");
        return true;
	}
	
	public double getLimiteCredito() {
        return limiteCredito;
    }
}

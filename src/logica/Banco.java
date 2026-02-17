package logica;

import java.util.HashMap;

public class Banco {
	private HashMap<Integer, Cuenta> cuentas;
	
	public HashMap<Integer, Cuenta> getCuentas() {
		return cuentas;
	}

	public Banco() {
		this.cuentas = new HashMap<Integer, Cuenta>();
	}
	
	public void crearCuenta(int numero) throws Exception {
		if(this.cuentas.containsKey(numero)) {
			throw new Exception("La cuenta " + numero + " ya existe");
		} else {
			this.cuentas.put(numero, new Cuenta(numero, 0));
		}
	}

	public void crearCuenta(int numero, int saldo) throws Exception {
		if(this.cuentas.containsKey(numero)) {
			throw new Exception("La cuenta " + numero + " ya existe");
		} else if (saldo < 0) {
			throw new Exception("El saldo no puede ser negativo");
		} else {
			this.cuentas.put(numero, new Cuenta(numero, saldo));
		}
	}
	
	public void depositar(int numero, int valor) throws Exception {
		if(!this.cuentas.containsKey(numero)) {
			throw new Exception("La cuenta " + numero + " no existe");
		} else {
			this.cuentas.get(numero).aumentarSaldo(valor);
		}
	}
	
	public void retirar(int numero, int valor) throws Exception {
		if(!this.cuentas.containsKey(numero)) {
			throw new Exception("La cuenta " + numero + " no existe");
		} else if (this.cuentas.get(numero).getSaldo() < valor) {
			throw new Exception("Saldo insuficiente");			
		} else {
			this.cuentas.get(numero).disminuirSaldo(valor);
		}
	}

	public void transferir(int numeroOrigen, int numeroDestino, int valor) throws Exception {
		this.retirar(numeroOrigen, valor);
		this.depositar(numeroDestino, valor);
	}
	
	
}

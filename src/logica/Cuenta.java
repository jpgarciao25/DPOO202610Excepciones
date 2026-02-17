package logica;

public class Cuenta {
	private int numero;
	private int saldo;
	
	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public int getSaldo() {
		return saldo;
	}

	public void setSaldo(int saldo) {
		this.saldo = saldo;
	}

	public Cuenta(int numero, int saldo) {
		this.numero = numero;
		this.saldo = saldo;
	}
	
	public void aumentarSaldo(int valor) {
		this.saldo += valor;
	}

	public void disminuirSaldo(int valor) {
		this.saldo -= valor;
	}
	
	@Override
	public String toString() {
		return this.numero + "\t" + this.saldo;
	}
}

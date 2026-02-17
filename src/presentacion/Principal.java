package presentacion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import logica.Banco;

public class Principal {
	private Banco banco;
	private BufferedReader br;
	
	public Principal() {
		this.banco = new Banco();
		this.br = new BufferedReader(new InputStreamReader(System.in));
		try {
			this.banco.crearCuenta(10);
			this.banco.crearCuenta(20, 1000);
			//this.banco.crearCuenta(10);
			this.banco.crearCuenta(30);
			int op;
			do {
				System.out.println("Digite:\n"
						+ "1. Depositar\n"
						+ "2. Retirar\n"
						+ "3. Transferir\n"
						+ "4. Imprimir Cuentas\n"
						+ "0. Salir\n");
				op = this.leerDato();
				if(op == 1) {
					int numero = this.leerDato();
					int valor = this.leerDato();
					this.banco.depositar(numero, valor);
				} else if (op == 4) {
					for(Integer numero : this.banco.getCuentas().keySet()) {
						System.out.println(this.banco.getCuentas().get(numero) + "\n");
					}
				}
			}while(op != 0);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		try {
			this.br.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int leerDato() {
		int dato = 0;
		try {
			dato = Integer.parseInt(this.br.readLine());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return dato;
	}
	
	
	public static void main(String[] args) {
		new Principal();
	}
}

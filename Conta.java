package Orientacaodeobjetos2;

public class Conta {

	double sacar;
	double depositar;
	int id;
	String tipo;
	double saldo;
	public double getSacar() {
		return sacar;
	}
	public void setSacar(double sacar) {
		this.sacar = sacar;
	}
	public double getDepositar() {
		return depositar;
	}
	public void setDepositar(double depositar) {
		this.depositar = depositar;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void sacar(double sacar) {
		if (saldo >= sacar) {
			saldo -= sacar;
		}else{
			System.out.println("Saldo insufisciente...");
		}
	}
	
	public void depositar(double depositar) {
		saldo += depositar;
	}
}

package Orientacaodeobjetos2;

public class Computador {

	String cor;
	String marca;
	String processador;
	double valor;
	String sistemaOperacional;
	public String getCor() {
	return cor;
	}
	public void setCor(String cor) {
	this.cor = cor;
	}
	public String getMarca() {
	return marca;
	}
	public void setMarca(String marca) {
	this.marca = marca;
	}
	public String getProcessador() {
	return processador;
	}
	public void setProcessador(String processador) {
	this.processador = processador;
	}
	public double getValor() {
	return valor;
	}
	public void setValor(double valor) {
	this.valor = valor;
	}
	public String getSistemaOperacional() {
	return sistemaOperacional;
	}
	public void setSistemaOperacional(String sistemaOperacional) {
	this.sistemaOperacional = sistemaOperacional;
	}
	public void exibirComputador() {
	System.out.println("");
	System.out.println("A cor do computador é: " + cor );
	System.out.println("A marca do computador é " + marca );
	System.out.println("O processador do computador " + processador );
	System.out.println("O valor do computador é: " + valor );
	System.out.println("O S.o do computador é: " + sistemaOperacional );
	}
	
	public void ligar() {
		System.out.println("O computador está ligando");
	}	
	public void desligar() {
		System.out.println("O computar está desligando");
	}
	public void conectar() {
		System.out.println("O mouse foi conectado");
	}
	public void desconectar() {
		System.out.println("O mouse foi desconectado");
	}
	public void colocar() {
		System.out.println("O cabo do headset foi colocado");
	}
	public void naocolocar() {
		System.out.println("O cabo do headset foi desconectado");
	}
	
	}
	



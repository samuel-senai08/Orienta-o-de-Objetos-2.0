package Orientacaodeobjetos2;

public class Cadeira {

	String material;
	String cor;
	String altura;
	double peso;
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getAltura() {
		return altura;
	}
	public void setAltura(String altura) {
		this.altura = altura;
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}
	
	public void Cadeiras() {
		System.out.println("");
		System.out.println("O Material da cadeira é"+ material);
		System.out.println("A Cor da cadeira é:" + cor);
		System.out.println(" A Altura é: ");
	}
	
	public void subir() {
		System.out.println("A cadeira está subindo");
	}
	
	public void girar() {
		System.out.println("A cadeira está girando");
	}
	
	public void descer() {
		System.out.println("A Cadeira está descendo");
	}
	
}

package Orientacaodeobjetos2;

public class ObjetoCadeira {
public static void main(String[] args) {
	
	Cadeira cadeira1 = new Cadeira();
	Cadeira cadeira2 = new Cadeira();
	
	cadeira1.setMaterial("vinil");
	cadeira1.setAltura("40cm");
	cadeira1.setCor("Preto");
	cadeira1.setPeso(4.42);
	
	cadeira2.setMaterial("Couro");
	cadeira2.setAltura("45cm");
	cadeira2.setCor("Vermelha");
	cadeira2.setPeso(5.00);
	
	System.out.println(cadeira1.getMaterial());
	System.out.println(cadeira1.getAltura());
	System.out.println(cadeira1.getCor());
	System.out.println(cadeira1.getPeso());
	
	System.out.println();
	
	System.out.println(cadeira2.getMaterial());
	System.out.println(cadeira2.getAltura());
	System.out.println(cadeira2.getCor());
	System.out.println(cadeira2.getPeso());
	
	cadeira2.subir();
	cadeira2.girar();
	cadeira2.descer();
	
	
}
}

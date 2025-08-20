package Orientacaodeobjetos2;

public class ObjetoComputador {
public static void main(String[] args) {
	
		Computador computador1 = new Computador();
		Computador computador2 = new Computador();
		
		computador1.setCor("Preto");
		computador1.setMarca("Samsung");
		computador1.setProcessador("Core i3");
		computador1.setSistemaOperacional("Linux");
		computador1.setValor(6000);
		
		System.out.println(computador1.getCor());
		System.out.println(computador1.getMarca());
		System.out.println(computador1.getProcessador());
		System.out.println(computador1.getSistemaOperacional());
		System.out.println(computador1.getValor());
		System.out.println();
		
		computador1.exibirComputador();
		
		System.out.println();
		
		computador1.ligar();
		computador1.desligar();
		computador1.conectar();
		computador1.desconectar();
		computador1.colocar();
		computador1.naocolocar();
	}
		

	

	

	
	
}


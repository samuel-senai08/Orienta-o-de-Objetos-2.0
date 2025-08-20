package Orientacaodeobjetos2;

import java.util.Scanner;

public class ObjetoConta {
public static void main(String[] args) {
	Conta conta1 = new Conta();
	
	Scanner ler = new Scanner(System.in); 
	
	System.out.println("Informe o valor que deseja depositar");
	double deposito = ler.nextDouble();
	
	
	conta1.depositar(deposito);
	
	
	conta1.sacar(3.00);
	System.out.println(conta1.getSaldo());
}
}

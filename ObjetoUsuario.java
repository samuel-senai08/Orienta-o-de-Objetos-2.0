package Orientacaodeobjetos2;

public class ObjetoUsuario {
public static void main(String[] args) {
	
	Usuario usuario1 = new Usuario();
	
	usuario1.setId("6666");
	usuario1.setNome("Samuel");
	usuario1.setSenha(3476);
	usuario1.setPermissao("Administrador");
	usuario1.setUsuario("Samuel_Bonifacio08");
	
	System.out.println();
	
	usuario1.exibirUsuario();
}
}

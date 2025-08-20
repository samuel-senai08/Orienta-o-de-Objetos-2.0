package Orientacaodeobjetos2;

public class ObjetoFornecedor {
public static void main(String[] args) {
	
	Fornecedor fornecedor1 = new Fornecedor();
	
	fornecedor1.setId(2222);
	fornecedor1.setRazaoSocial("Serviço Social do Industria");
	fornecedor1.setNomeFantasia("SESI");
	fornecedor1.setCnpj("185.567/0001-27");
	fornecedor1.setEndereco("Rua Padre António Brunetti");
	fornecedor1.setFone("15 3275-7920");
	fornecedor1.setEmail("samuel.bonifacio@portalsesisp.org.br");
	fornecedor1.setInscricaoEstadual("128.345.987.123");
	
	fornecedor1.Fornecer();
	fornecedor1.GerarLucro();
	fornecedor1.PerderLucro();
	
	
}
}

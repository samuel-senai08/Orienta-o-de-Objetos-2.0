package Orientacaodeobjetos2;

public class Usuario {

	String id;
	String nome;
	int senha;
	String permissao;
	String usuario;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getSenha() {
		return senha;
	}
	public void setSenha(int senha) {
		this.senha = senha;
	}
	public String getPermissao() {
		return permissao;
	}
	public void setPermissao(String permissao) {
		this.permissao = permissao;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	public void exibirUsuario() {
		System.out.println("");
		System.out.println("O seu ID é:" + id);
		System.out.println("O seu nome é:" + nome);
		System.out.println("A sua Senha é:" + senha);
		System.out.println("A sua permissão é:" + permissao);
		System.out.println("O seu usuário é:" + usuario);
	}
	
	
}

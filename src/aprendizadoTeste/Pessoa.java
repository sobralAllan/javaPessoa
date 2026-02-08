package aprendizadoTeste;

public class Pessoa {
	public int codigo;
	public String nome;
	public int telefone;
	public double salario;
	public String endereco;
	
	public Pessoa() {
		this.codigo = 0;
		this.nome = "";
		this.telefone = 0;
		this.salario = 0;
		this.endereco = "";
	}//fim do construtor
	
	public Pessoa(int codigo, String nome, int telefone, double salario, String endereco) {
		this.nome = nome;
		this.telefone = telefone;
		this.salario = salario;
		this.endereco = endereco;
	}//fim da classe Pessoa
	
	public int getCodigo() {
		return this.codigo;
	}//fim do método
	
	public String getNome() {
		return this.nome;
	}//fim do Método
	
	public int getTelefone() {
		return this.telefone;
	}//fim do método
	
	public double getSalario() {
		return this.salario;
	}//fim do método
	
	public String getEndereco() {
		return this.endereco;
	}//fim do método
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}//fim do método
	
	public void setNome(String nome) {
		this.nome = nome;
	}//fim do método
	
	public void setTelefone(int telefone) {
		this.telefone = telefone;
	}//fim do método
	
	public void setSalario(double salario) {
		this.salario = salario;
	}//fim do método
	
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}//fim do método
	
	public String imprimir() {
		return "\nCódigo: "   + getCodigo()   +
			   "\nNome: "     + getNome()     +
			   "\nTelefone: " + getTelefone() + 
			   "\nSalário: "  + getSalario()  +
			   "\nEndereço: " + getEndereco();
	}//fim do método
}//fim da classe pessoa

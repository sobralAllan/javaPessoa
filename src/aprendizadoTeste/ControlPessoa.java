package aprendizadoTeste;

public class ControlPessoa {
	Pessoa person = new Pessoa();
	
	public ControlPessoa() {
		person = new Pessoa();
	}//fim do método
	
	public ControlPessoa(int codigo, String nome, int telefone, double salario, String endereco) {
		person = new Pessoa(codigo, nome, telefone, salario, endereco);
	}//fim do controlPessoa
	
	public String imprimir() {
		return person.imprimir();
	}//fim do método	
}//fim da classe

package aprendizadoTeste;
import java.util.Scanner;

public class Main {
	public String nome;
	public int telefone;
	public double salario;
	public String endereco;
	ControlPessoa controle = new ControlPessoa();
	
	
	public static void main(String[] args) {	
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("\nInforme o código: ");
		int codigo = Integer.parseInt(entrada.nextLine());
		
		System.out.println("\nInforme o nome: ");
		String nome = entrada.nextLine();
		
		System.out.println("\nInforme o telefone: ");
		int telefone = Integer.parseInt(entrada.nextLine());
		
		System.out.println("\nInforme o salário: ");
		double salario = Double.parseDouble(entrada.nextLine());
		
		System.out.println("Informe o endereço");
		String endereco = entrada.nextLine();
		
		ControlPessoa controle = new ControlPessoa(codigo, nome, telefone, salario, endereco);
		System.out.println(controle.imprimir());
		entrada.close();
	}//fim do método
}//fim da classe

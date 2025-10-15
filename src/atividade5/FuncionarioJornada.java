package atividade5;

public class FuncionarioJornada extends Funcionario {
	
	private double salarioHora;
	private int horasTrabalhadas;
	private double salario;
	
	public FuncionarioJornada(long id, String nome, String telefone, int matricula, String endereco, int horasTrabalhadas, double salarioHora) {
		super(id, nome, telefone, matricula, endereco);
		this.horasTrabalhadas = horasTrabalhadas;
		this.salarioHora = salarioHora;
	}
	
	public void calculaSalario() {
		salario = horasTrabalhadas * salarioHora;
		System.out.println("Salário: R$ " + salario);
	}
	
}

package atividade5;

public class FuncionarioHorista extends Funcionario {
	
	private double valorHora;
	private int quantidadeHoras;
	private double salario;
	

	public FuncionarioHorista(long id, String nome, String telefone, int matricula, String endereco, int quantidadeHoras, double valorHora) {
		super(id, nome, telefone, matricula, endereco);
		this.quantidadeHoras = quantidadeHoras;
		this.valorHora = valorHora;
		
	}
	public void calculaSalario() {
		salario = valorHora * quantidadeHoras;
		System.out.println("Salário: R$ "+ salario);
	}
}

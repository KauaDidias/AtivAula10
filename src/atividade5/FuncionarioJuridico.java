package atividade5;

public class FuncionarioJuridico extends Funcionario {
	private double valorBruto;
	private double imposto;
	private double salario;

	public FuncionarioJuridico(long id, String nome, String telefone, int matricula, String endereco, double imposto, double valorBruto) {
		super(id, nome, telefone, matricula, endereco);
		this.imposto = imposto;
		this.valorBruto = valorBruto;
	}

	public void calculaSalario() {
		salario = valorBruto - imposto;
		System.out.println("Salário: R$ " + salario);
		
	}

}

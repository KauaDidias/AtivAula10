package atividade5;

public class ObjetoFuncionario {
	public static void main(String[] args) {
		FuncionarioHorista func1 = new FuncionarioHorista(001, "José", "15 995544303", 001, "Cidade das Lágrima - Rua Chorosa, 890", 72, 10);
		func1.exibirFuncionario();
		func1.calculaSalario();
		
		FuncionarioJornada func2 = new FuncionarioJornada(002, "Maria da Silva", "11 9549390494", 002, "Peruíbe", 10, 200);
		func2.exibirFuncionario();
		func2.calculaSalario();
		
		FuncionarioJuridico func3 = new FuncionarioJuridico(003, "Bruna", "21 4390234905", 003, "Itapetininga", 234, 2000);
		func3.exibirFuncionario();
		func3.calculaSalario();
	}
}

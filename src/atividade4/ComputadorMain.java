package atividade4;

public class ComputadorMain {
	public static void main(String[] args) {
		ComputadorGamer pcGamer = new ComputadorGamer();
		ComputadorHome pcHome = new ComputadorHome();
		
		System.out.println("PC Gamer: ");
		pcGamer.ligar();
		pcGamer.carregarSistema();
		pcGamer.desligar();
		pcGamer.reiniciar();
		System.out.println("-------------------------------");
		System.out.println("PC Home: ");
		pcHome.ligar();
		pcHome.carregarSistema();
		pcHome.desligar();
		pcHome.reiniciar();
	}
}

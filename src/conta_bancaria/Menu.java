package conta_bancaria;

import java.util.Scanner;

import conta_bancaria.model.Conta;
import conta_bancaria.util.Cores;
import conta_bancaria.model.ContaCorrente;
import conta_bancaria.model.ContaPoupanca;

public class Menu {
	public static void main(String[] args) {
		
		//Teste da classe conta
		
		//instanciar um novo objeto da classe conta
		Conta c1 = new Conta(1, 123, 1, "Adriana abc", 10000.0f);
		
		
		c1.visualizar ();
		
		
		c1.setSaldo(15000.0f);
		c1.setTitular("Maria abc");
		c1.visualizar();
		
		
		c1.sacar(12000.0f);
		c1.visualizar();
		
		
		c1.depositar(5000.0f);
		c1.visualizar();
		
		// Teste Conta Corrente

		ContaCorrente cc1 = new ContaCorrente(
			2,
			123,
			1,
			"Joãylson Pereira",
			5000.0f,
			100.0f
		);

		cc1.visualizar();

		cc1.sacar(1000.0f);
		cc1.visualizar();


		// Teste Conta Poupança

		ContaPoupanca cp1 = new ContaPoupanca(
			3,
			123,
			2,
			"Maryzinetthy Souza",
			8000.0f,
			51
		);

		cp1.visualizar();

		cp1.depositar(2000.0f);
		cp1.visualizar();
		
		Scanner leia = new Scanner(System.in);
		
		int opcao;
	
	while (true) {
	
		System.out.println(Cores.TEXT_YELLOW + Cores.ANSI_BLACK_BACKGROUND
				+"______________________________");
		System.out.println("______________________________________");
		System.out.println("|                                     |");
		System.out.println("|                                     |");
		System.out.println("|               banco x               |");
		System.out.println("|                                     |");
		System.out.println("| 1 - Criar conta                     |");
		System.out.println("| 2 - Listar todas as contas          |");
		System.out.println("| 3- Buscar conta por numero          |");
		System.out.println("| 4 - Atualizar dados da conta        |");
		System.out.println("| 5 - Apagar conta                    |");
		System.out.println("| 6 - Sacar                           |");
		System.out.println("| 7 - Depositar                       |");
		System.out.println("| 8 - Transferir valores entre contas |");
		System.out.println("| 0 - Sair                            |");
		System.out.println("|                                     |");
		System.out.println("|                                     |");
		System.out.println("______________________________________");
		System.out.println("|                                     |");
		System.out.println("|  entre com a opção desejada:        |");
		System.out.println("______________________________________" + Cores.TEXT_RESET);
	
		opcao = leia.nextInt();
		if (opcao == 0) {
			System.out.println("banco x - encerrando por aqui");
			sobre();
			 leia.close();
			 System.exit(0);
		}
		switch (opcao) {
		case 1:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Criar Conta\n\n");

			break;
		case 2:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Listar todas as Contas\n\n");

			break;
		case 3:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Consultar dados da Conta - por número\n\n");

			break;
		case 4:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Atualizar dados da Conta\n\n");

			break;
		case 5:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Apagar a Conta\n\n");

			break;
		case 6:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Saque\n\n");

			break;
		case 7:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Depósito\n\n");

			break;
		case 8:
			System.out.println(Cores.TEXT_WHITE_BOLD + "Transferência entre Contas\n\n");

			break;
		default:
			System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n");
			break;
		}
	}
}
	public static void sobre() {
		System.out.println("Projeto desenvolvido por Rafael Scherer");
		System.out.println(" https://github.com/rafaelscherer3 ");
		
	}
	
}

package encapsulamento;

import java.util.Scanner;

public class ContaEstruturado {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("\t== Banco Central ==");
		System.out.println("\nBom dia, seja bem-vindo(a) ao nosso Banco!");

		System.out.println("\nInforme seu nome:");
		String nome = sc.next();

		System.out.print("Informe o saldo inicial: R$ ");
		double saldoInicial = sc.nextDouble();

		ContaBancaria cb = new ContaBancaria(saldoInicial, nome, 0, 0, 0, "");

		System.out.println("\n" + nome + ", o que você gostaria de fazer hoje?");
		System.out.println("\nPor favor informe abaixo");

		int opcao = 0;

		while (opcao != 4) {
			System.out.println("\n1 - Consultar saldo");
			System.out.println("2 - Depositar");
			System.out.println("3 - Sacar");
			System.out.println("4 - Sair");

			System.out.print("\nDigite o número da opção: ");
			opcao = sc.nextInt();

			if (opcao == 1) {
				System.out.println("\nVocê escolheu == consultar saldo ==");
				System.out.println("\nSeu saldo atual é: R$ " + cb.getConsultarSaldo());

			} else if (opcao == 2) {
				System.out.println("\nVocê escolheu == fazer um depósito ==");
				System.out.print("\nDigite o valor para depositar: R$ ");
				double valor = sc.nextDouble();
				double novoSaldo = cb.getConsultarSaldo() + valor;

				cb = new ContaBancaria(novoSaldo, nome, 0, valor, valor, "");
				System.out.println("\nDepósito realizado com sucesso!");
				System.out.println("\nNovo saldo: R$ " + cb.getConsultarSaldo());

			} else if (opcao == 3) {
				System.out.println("\nVocê escolheu == fazer um saque ==");
				System.out.print("\nDigite o valor para sacar: R$ ");
				double valor = sc.nextDouble();

				if (valor <= cb.getConsultarSaldo()) {
					double novoSaldo = cb.getConsultarSaldo() - valor;
					cb = new ContaBancaria(novoSaldo, nome, valor, 0, valor, "");
					System.out.println("\nSaque realizado com sucesso!");
					System.out.println("\nNovo saldo: R$ " + cb.getConsultarSaldo());
				} else {
					System.out.println("\nSaldo insuficiente!");
				}

			} else if (opcao == 4) {
				System.out.println("\nVocê escolheu == sair ==");
				System.out.println("\nObrigado por usar nosso banco. Até logo!");

			} else {
				System.out.println("\nOpção inválida! Tente novamente.");
			}
		}

		sc.close();
	}
}

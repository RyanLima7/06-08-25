package encapsulamento;

import java.util.Scanner;

public class MainExplicacao {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Conta ct = new Conta();

		System.out.println("Bem-Vindo, digite o valor do depósito inicial");
		ct.depositar(sc.nextDouble());
		System.out.println("Seu saldo atual é : " + ct.getSaldo());

		System.out.println();
		ct.sacar(sc.nextDouble());
		
		sc.close();

	}}

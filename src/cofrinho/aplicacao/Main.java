package cofrinho.aplicacao;

import java.util.Locale;
import java.util.Scanner;

import cofrinho.entities.Cofre;

public class Main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Cofre cofre = new Cofre();

		int opcao = -1;
		while (opcao != 0) {

			System.out.println("OPÇÃO 1: VER SALDO ");
			System.out.println("OPÇÃO 2: DEPOSITAR ");
			System.out.println("OPÇÃO 3: SACAR ");
			System.out.println("OPÇÃO 0: SAIR! ");

			System.out.println("Digite a opção desejada: ");
			opcao = sc.nextInt();

			if (opcao == 1) {
				System.out.println(cofre.getSaldo());
			}
			else if (opcao == 2) {
				System.out.println("Qual valor deseja guardar? ");
				double valor = sc.nextDouble();
				cofre.guardar(valor);
			}
			else if (opcao == 3) {
				System.out.println("Qual valor deseja retirar? ");
				double valor = sc.nextDouble();
				cofre.retirar(valor);
			}
			else if (opcao == 0) {
				System.out.println("Obrigado, até mais!");
			}
			else {
				System.out.println("Opção invalida. ");
			}
			
		}
		sc.close();
	}

}

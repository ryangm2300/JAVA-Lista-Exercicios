package GuilhermeRyan;

import java.util.Scanner;

public class Graf33 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF33 -  Menu com opção de sair ");
		System.out.println("************************************** ");
		
        int opcao;
        do {
            System.out.println("\n1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1)
                System.out.println("Você escolheu a mensagem!");
        } while (opcao != 2);
        System.out.println("Programa encerrado.");
	}

}

package GuilhermeRyan;

import java.util.Scanner;

public class Graf30 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF30 -  Menu até escolher sair ");
		System.out.println("************************************** ");
		
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("\nMenu:");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar Data");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1)
                System.out.println("Olá, usuário!");
            else if (opcao == 2)
                System.out.println("Hoje é um bom dia para programar!");
            else if (opcao != 3)
                System.out.println("Opção inválida!");
        }
        System.out.println("Programa encerrado.");

        sc.close();
	}

}

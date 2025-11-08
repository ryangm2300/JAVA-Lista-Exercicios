package GuilhermeRyan;

import java.util.Scanner;

public class Graf38 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF38 -  Confirmar saída com 's' ");
		System.out.println("************************************** ");
		
        char sair;
        do {
            System.out.print("Deseja sair? (s/n): ");
            sair = sc.next().toLowerCase().charAt(0);
        } while (sair != 's');
        System.out.println("Saindo...");
	}

}

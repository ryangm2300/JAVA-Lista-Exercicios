package GuilhermeRyan;

import java.util.Scanner;

public class Graf02 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF02 -  Par ou ímpar ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int n2 = sc.nextInt();
        if (n2 % 2 == 0) System.out.println("Par");
        else System.out.println("Ímpar");
	}

}

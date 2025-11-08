package GuilhermeRyan;

import java.util.Scanner;

public class Graf32 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF32 -  Tabuada de um número ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número para ver a tabuada: ");
        int n = sc.nextInt();
        int j = 1;
        do {
            System.out.println(n + " x " + j + " = " + (n * j));
            j++;
        } while (j <= 10);
	}

}

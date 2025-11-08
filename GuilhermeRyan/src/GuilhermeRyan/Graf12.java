package GuilhermeRyan;

import java.util.Scanner;

public class Graf12 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF12 -  Tabuada de um número* ");
		System.out.println("************************************** ");
		
		int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) System.out.println(n + " x " + i + " = " + (n * i));
	}

}

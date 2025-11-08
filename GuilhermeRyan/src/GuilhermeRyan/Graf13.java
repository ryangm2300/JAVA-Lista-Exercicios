package GuilhermeRyan;

import java.util.Scanner;

public class Graf13 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF13 -  Soma dos 100 primeiros números naturais ");
		System.out.println("************************************** ");
		
		int soma = 0;
        for (int i = 1; i <= 100; i++) soma += i;
        System.out.println("Soma: " + soma);
	}

}

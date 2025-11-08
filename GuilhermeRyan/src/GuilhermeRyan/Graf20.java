package GuilhermeRyan;

import java.util.Scanner;

public class Graf20 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF20 -  Números de Fibonacci (n termos) ");
		System.out.println("************************************** ");
		
        System.out.print("Quantos termos de Fibonacci? ");
        int termos = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 1; i <= termos; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
	}

}

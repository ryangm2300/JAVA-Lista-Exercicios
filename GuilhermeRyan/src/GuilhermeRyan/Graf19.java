package GuilhermeRyan;

import java.util.Scanner;

public class Graf19 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF19 -  Verificar se um número é primo ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        int divisores = 0;
        for (int i = 1; i <= num; i++)
            if (num % i == 0) divisores++;
        if (divisores == 2) System.out.println("Primo");
        else System.out.println("Não é primo");
	}

}

package GuilhermeRyan;

import java.util.Scanner;

public class Graf26 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF26 -  Número primo com while ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        int divisor = 1, contDiv = 0;
        while (divisor <= num) {
            if (num % divisor == 0) contDiv++;
            divisor++;
        }
        if (contDiv == 2)
            System.out.println("O número é primo.");
        else
            System.out.println("O número não é primo.");
	}

}

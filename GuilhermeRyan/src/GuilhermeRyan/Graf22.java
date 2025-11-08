package GuilhermeRyan;

import java.util.Scanner;

public class Graf22 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF22 -  Soma de números até digitar zero* ");
		System.out.println("************************************** ");
		
        int soma = 0, num = 1;
        while (num != 0) {
            System.out.print("Digite um número (0 para sair): ");
            num = sc.nextInt();
            soma += num;
        } 
        System.out.println("Soma total: " + soma);
	}

}

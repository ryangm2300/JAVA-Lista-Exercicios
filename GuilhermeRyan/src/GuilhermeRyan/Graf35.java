package GuilhermeRyan;

import java.util.Scanner;

public class Graf35 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF35 -  Número positivo obrigatório ");
		System.out.println("************************************** ");
		
        int numPos;
        do {
            System.out.print("Digite um número positivo: ");
            numPos = sc.nextInt();
        } while (numPos <= 0);
        System.out.println("Número aceito!");
	}

}

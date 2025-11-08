package GuilhermeRyan;

import java.util.Scanner;

public class Graf39 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF39 -  Validar número entre 1 e 5 ");
		System.out.println("************************************** ");
		
        int num;
        do {
            System.out.print("Digite um número entre 1 e 5: ");
            num = sc.nextInt();
        } while (num < 1 || num > 5);
        System.out.println("Número válido: " + num);
	}

}

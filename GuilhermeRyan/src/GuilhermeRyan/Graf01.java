package GuilhermeRyan;

import java.util.Scanner;

public class Graf01 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF01 -  Número positivo ou negativo ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int n1 = sc.nextInt();
        if (n1 >= 0) System.out.println("Positivo");
        else System.out.println("Negativo");
	}

}

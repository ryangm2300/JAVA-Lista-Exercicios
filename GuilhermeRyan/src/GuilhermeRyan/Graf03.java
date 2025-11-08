package GuilhermeRyan;

import java.util.Scanner;

public class Graf03 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF03 -  Maior de dois números ");
		System.out.println("************************************** ");
		
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        if (a > b) System.out.println("Maior: " + a);
        else System.out.println("Maior: " + b);
	}

}

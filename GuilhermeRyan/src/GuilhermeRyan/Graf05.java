package GuilhermeRyan;

import java.util.Scanner;

public class Graf05 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF05 -  Notas e aprovação ");
		System.out.println("************************************** ");
		
        System.out.print("Digite a nota: ");
        double nota = sc.nextDouble();
        if (nota >= 6) System.out.println("Aprovado");
        else System.out.println("Reprovado");
	}

}

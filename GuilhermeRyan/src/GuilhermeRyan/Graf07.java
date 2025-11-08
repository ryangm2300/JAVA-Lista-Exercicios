package GuilhermeRyan;

import java.util.Scanner;

public class Graf07 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF07 -  Triângulo válido    ");
		System.out.println("************************************** ");
		
        System.out.print("Digite os três lados do triângulo: ");
        int l1 = sc.nextInt(), l2 = sc.nextInt(), l3 = sc.nextInt();
        if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1)
            System.out.println("Triângulo válido");
        else
            System.out.println("Triângulo inválido");
	}

}

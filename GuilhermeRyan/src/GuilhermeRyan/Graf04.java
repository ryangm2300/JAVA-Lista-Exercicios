package GuilhermeRyan;

import java.util.Scanner;

public class Graf04 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF04 -  Pode votar? ");
		System.out.println("************************************** ");
		
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        if (idade >= 16) System.out.println("Pode votar");
        else System.out.println("Não pode votar");
	}

}

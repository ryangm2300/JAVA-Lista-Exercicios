package GuilhermeRyan;

import java.util.Scanner;

public class Graf15 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF15 -  Fatorial de um número ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int fat = sc.nextInt();
        int resultado = 1;
        for (int i = 1; i <= fat; i++) resultado *= i;
        System.out.println("Fatorial: " + resultado);
	}

}

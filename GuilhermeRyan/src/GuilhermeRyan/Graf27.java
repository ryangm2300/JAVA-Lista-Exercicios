package GuilhermeRyan;

import java.util.Scanner;

public class Graf27 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF27 -  Quantidade de números ímpares digitados ");
		System.out.println("************************************** ");
		
        int contador = 1, impares = 0;
        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º número: ");
            int valor = sc.nextInt();
            if (valor % 2 != 0) impares++;
            contador++;
        }
        System.out.println("Quantidade de números ímpares: " + impares);
	}

}

package GuilhermeRyan;

import java.util.Scanner;

public class Graf24 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF24 -  Verificar se um número é positivo ");
		System.out.println("************************************** ");
		
        int n = 0;
        while (n <= 0) {
            System.out.print("Digite um número positivo: ");
            n = sc.nextInt();
        }
        System.out.println("Número aceito!");
	}

}

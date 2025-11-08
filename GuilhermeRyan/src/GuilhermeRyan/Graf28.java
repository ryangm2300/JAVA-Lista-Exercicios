package GuilhermeRyan;

import java.util.Scanner;

public class Graf28 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF28 -  Soma dos pares entre 1 e 100 ");
		System.out.println("************************************** ");
		
        int i = 1, soma = 0;
        while (i <= 100) {
            if (i % 2 == 0) soma += i;
            i++;
        }
        System.out.println("Soma dos pares de 1 a 100: " + soma);
	}

}

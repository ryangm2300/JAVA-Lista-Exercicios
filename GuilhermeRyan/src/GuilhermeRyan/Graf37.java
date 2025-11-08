package GuilhermeRyan;

import java.util.Scanner;

public class Graf37 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF37 -  Soma até o número ser múltiplo de 10 ");
		System.out.println("************************************** ");
		
        int soma = 0, valor;
        do {
            System.out.print("Digite um número: ");
            valor = sc.nextInt();
            soma += valor;
        } while (valor % 10 != 0);
        System.out.println("Soma total: " + soma);
	}

}

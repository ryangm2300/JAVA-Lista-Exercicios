package GuilhermeRyan;

import java.util.Scanner;

public class Graf40 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF40 -  Ler números e mostrar o maior (até digitar negativo) ");
		System.out.println("************************************** ");
		
        int maior = Integer.MIN_VALUE, n2;
        do {
            System.out.print("Digite um número (negativo para sair): ");
            n2 = sc.nextInt();
            if (n2 >= 0 && n2 > maior)
                maior = n2;
        } while (n2 >= 0);
        System.out.println("Maior número digitado: " + maior);

        sc.close();
	}

}

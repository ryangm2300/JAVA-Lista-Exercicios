package GuilhermeRyan;

import java.util.Scanner;

public class Graf10 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF10 -  Ano bissexto        ");
		System.out.println("************************************** ");
		
        System.out.print("Digite o ano: ");
        int ano = sc.nextInt();
        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0)
            System.out.println("Ano bissexto");
        else
            System.out.println("Não é bissexto");

        sc.close();
	}

}

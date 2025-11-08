package GuilhermeRyan;

import java.util.Scanner;

public class Graf06 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF06 -  Múltiplo de 3 e/ou 5 ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número: ");
        int n3 = sc.nextInt();
        if (n3 % 3 == 0 && n3 % 5 == 0) System.out.println("Múltiplo de 3 e 5");
        else if (n3 % 3 == 0) System.out.println("Múltiplo de 3");
        else if (n3 % 5 == 0) System.out.println("Múltiplo de 5");
        else System.out.println("Não é múltiplo de 3 nem de 5");
	}

}

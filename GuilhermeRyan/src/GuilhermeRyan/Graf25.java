package GuilhermeRyan;

import java.util.Scanner;

public class Graf25 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF25 -  Tabuada com while ");
		System.out.println("************************************** ");
		
        System.out.print("Número: ");
        int tab = sc.nextInt(), j = 1;
        while (j <= 10) {
            System.out.println(tab + " x " + j + " = " + (tab * j));
            j++;
        }
	}

}

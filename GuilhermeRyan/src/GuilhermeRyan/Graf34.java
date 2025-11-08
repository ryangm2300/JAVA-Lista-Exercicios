package GuilhermeRyan;

import java.util.Scanner;

public class Graf34 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF34 -  Pedir senha até acertar ");
		System.out.println("************************************** ");
		
        int senha;
        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        } while (senha != 1111);
        System.out.println("Acesso liberado!");
	}

}

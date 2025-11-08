package GuilhermeRyan;

import java.util.Scanner;

public class Graf23 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF23 -  Senha correta ");
		System.out.println("************************************** ");
		
        int senha = 0;
        while (senha != 1234) {
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        }
        System.out.println("Acesso permitido!");
	}

}

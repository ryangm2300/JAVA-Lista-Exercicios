package GuilhermeRyan;

import java.util.Scanner;

public class Graf29 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF29 -  Contar dígitos de um número ");
		System.out.println("************************************** ");
		
        System.out.print("Digite um número positivo: ");
        int numero = sc.nextInt();
        int digitos = 0;
        while (numero > 0) {
            numero /= 10;
            digitos++;
        }
        System.out.println("Quantidade de dígitos: " + digitos);
	}

}

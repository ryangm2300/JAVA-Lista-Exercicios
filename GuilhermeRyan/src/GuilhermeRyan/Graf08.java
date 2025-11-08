package GuilhermeRyan;

import java.util.Scanner;

public class Graf08 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF08 -  Login simples       ");
		System.out.println("************************************** ");
		
        sc.nextLine();
        System.out.print("Usuário: ");
        String user = sc.nextLine();
        System.out.print("Senha: ");
        String pass = sc.nextLine();
        if (user.equals("admin") && pass.equals("1234"))
            System.out.println("Login bem-sucedido");
        else
            System.out.println("Usuário ou senha incorretos");

	}

}

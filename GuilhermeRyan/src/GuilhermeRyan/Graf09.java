package GuilhermeRyan;

import java.util.Scanner;

public class Graf09 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************************** ");
		System.out.println("* Aluno: Guilherme Ryan - RA 0023922   ");
		System.out.println("* Classe GRAF09 -  Ordem crescente (três números) ");
		System.out.println("************************************** ");
		
        System.out.print("Digite três números: ");
        int x = sc.nextInt(), y = sc.nextInt(), z = sc.nextInt();
        int[] nums = {x, y, z};
        java.util.Arrays.sort(nums);
        System.out.println("Em ordem crescente: " + nums[0] + ", " + nums[1] + ", " + nums[2]);
	}

}

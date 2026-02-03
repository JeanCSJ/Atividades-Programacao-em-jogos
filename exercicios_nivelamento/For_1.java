package exercicios_nivelamento;

import java.util.Scanner;

public class For_1 {
	//1) Crie um programa, que monte uma tabuada de qualquer número. Utilize o laço For.
	public static void main(String[] args) {
		int n = 0;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println();
			System.out.println("Digite o numero que deseja ver a tabuada ou -1 para encerrar");
			n = sc.nextInt();
			System.out.println();
			if (n != -1) {
				for (int i = 1; i <= 10; i++) {
					System.out.println(n + " x " + i + " = " + n*i);
				}
			}
		} while (n != -1);
		sc.close();
	}

}

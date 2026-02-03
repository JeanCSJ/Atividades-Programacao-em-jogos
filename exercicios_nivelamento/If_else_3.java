package exercicios_nivelamento;

import java.util.Scanner;

public class If_else_3 {
	//3) Faça um script que informe três números, verifique (usando if e else), e mostre o maior deles.
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 1;
		int n;
		int maior;
		
		System.out.println("Digite 3 números para receber o maior deles");
		maior = sc.nextInt();
		while (i <= 2) {
			n = sc.nextInt();
			if(n > maior) {
				maior = n;
				i++;
			} else {
				i++;
			}
		}
		System.out.println("O maior deles é " + maior);
		sc.close();
	}
}

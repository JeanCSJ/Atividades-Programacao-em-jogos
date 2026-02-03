package exercicios_nivelamento;

import java.util.Scanner;

public class If_else_2 {
	//2) Faça um script que verifique (usando if e else) se uma letra digitada é “F” ou “M”.
	//Conforme a letra escrever: F – Feminino, M- Masculino, Sexo inválido.
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char genero;
		
		System.out.print("Digite seu gênero, M para masculino e F para feminino: ");
		genero = sc.next().charAt(0);
		if (genero == 'M') {
			System.out.println("M – Masculino");
		}else if(genero == 'F') {
			System.out.println("F – Feminino");
		}else {
			System.out.println("Sexo inválido");
		}
		
		sc.close();
	}
}

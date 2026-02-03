package exercicios_nivelamento;

import java.util.Scanner;

public class funcoes {
	//1. Crie uma função que exibe uma mensagem de alerta na tela.
	void alerta() {
		System.out.println("Alerta!!! Alerta!!! Alerta!!! Alerta!!! Alerta!!! Alerta!!! Alerta!!! Alerta!!!");
	}
	//2. Crie uma função que solicite ao usuário que digite um número e exiba-o no console.
	void digitarNumero() {
		Scanner sc = new Scanner(System.in);
		int n;
		
		System.out.print("Digite um número: ");
		n = sc.nextInt();
		System.out.println("Você digitou o número " + n);
		sc.close();
	}
	//3. Crie uma função que receba dois parâmetros numéricos e retorne o resultado de uma operação matemática
	//(como adição, subtração, multiplicação ou divisão).
	int soma(int n1, int n2) {
		return n1 + n2;
	}
	//4. Crie uma função que receba um array como parâmetro e exiba cada um dos elementos no console.
	void soletrarArray(int array[]) {
		for (int n = 0; n < array.length; n++) {
			System.out.print(array[n] + " ");
		}
	}
	//5. Crie uma função que receba um número como parâmetro e retorne se ele é positivo, negativo ou zero.
	String oNumeroE(int n) {
		if(n < 0) {
			return "negativo";
		} else if(n > 0) {
			return "positivo";
		}else {
			return "zero";
		}
	}
	//6. Crie uma função que receba um array de números e use uma estrutura de repetição para somar todos eles.
	int somarArray(int array[]) {
		int soma = 0;
		for (int n = 0; n < array.length; n++) {
			soma += array[n];
		}
		return soma;
	}
	//7. Crie uma função que receba dois arrays como parâmetros e retorne um novo
	//array com os elementos dos dois primeiros arrays intercalados.
	int[] juntarArray(int array1[], int array2[]) {
		int n = 0;
		int novoArray[] =new int[array1.length + array2.length];
		int novoArrayMarcador = 0;
		while (novoArrayMarcador < novoArray.length) {
			if(n < array1.length) {
				novoArray[novoArrayMarcador] = array1[n];
				novoArrayMarcador++;
			}
			if(n < array2.length) {
				novoArray[novoArrayMarcador] = array2[n];
				novoArrayMarcador++;
			}
			n++;
		}
		return novoArray;
	}
	//8. Crie uma função que receba uma string como parâmetro e retorne a mesma string em maiúsculas.
	String tudoMaiusculo(String texto) {
		return texto.toUpperCase();
	}
	//9. Crie uma função que receba uma string como parâmetro e retorne primeira letra maiúscula e o restante minúsculo.
	String PrimeiraLetraMaiuscula(String texto) {
		StringBuilder sb = new StringBuilder();
		char caractere;
		
		for (int n = 0; n < texto.length(); n++) {
			if(n == 0) {
				caractere = texto.charAt(n);
				sb.append(Character.toUpperCase(caractere));
			}else {
				caractere = texto.charAt(n);
				sb.append(Character.toLowerCase(caractere));
			}
		}
		return sb.toString();
	}
	//10.Crie uma função que receba uma string como parâmetro e retorne a mesma na vertical (uma letra debaixo da outra).
	String stringVertical(String texto) {
		StringBuilder sb = new StringBuilder();
		
		for (int n = 0; n < texto.length(); n++) {
			sb.append(texto.charAt(n));
			sb.append("\n");
		}
		return sb.toString();
	}
}

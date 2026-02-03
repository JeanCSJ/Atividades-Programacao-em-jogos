package exercicios_nivelamento;

import java.util.Scanner;

public class If_else_1 {
	//1) Faça um script que informe duas notas de um estudante. Em seguida ele deve calcular
	//a média do aluno e dar o seguinte resultado:
	//a) A mensagem "Aprovado", se a média alcançada for maior ou igual a sete;
	//b) A mensagem "Reprovado", se a média for menor do que sete;
	//c) A mensagem "Aprovado com Distinção", se a média for igual a dez.
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		float nt1;
		float nt2;
		float media;
		
		System.out.println();
		System.out.print("Digite a 1° nota: ");
		nt1 = sc.nextFloat();
		System.out.print("Digite a 2° nota: ");
		nt2 = sc.nextFloat();
		media = (nt1 + nt2)/2;
		System.out.print("A média desse aluno é: " + media);
		if (media == 10) {
			System.out.println(", Aprovado com Distinção");
		}else if(media >= 7) {
			System.out.println(", Aprovado");
		}else {
			System.out.println(", Reprovado");
		}
		
		sc.close();
	}

}

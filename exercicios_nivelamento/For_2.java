package exercicios_nivelamento;

public class For_2 {
	//2) Faça um programa, que imprima na tela apenas os números ímpares entre 1 e 50. Utilize o laço For.
	public static void main(String[] args) {
		for (int n = 1; n <= 50; n++) {
			if (n % 2 != 0) {
				System.out.print(n + " ");
			}
		}

	}

}

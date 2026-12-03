import java.util.Scanner;

public class DivisoresDeUmNumero {

	public static int[] obterDivisores(int num) {
		int cont = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				cont++;
			}
		}

		int[] divisores = new int[cont];
		int pos = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				divisores[pos++] = i;
			}
		}
		return divisores;
	}

	public static int cont(int num) {
		int cont = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				cont++;
			}
		}
		return cont;
	}

	public static int somar(int[] divisores) {
		int soma = 0;
		for (int d : divisores) {
			soma += d;
		}
		return soma;
	}

	public static boolean ehPrimo(int[] divisores) {
		return divisores.length == 2;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		int[] divisores = obterDivisores(num);

		System.out.print(divisores.length + " divisor(es):");
		for (int d : divisores) {
			System.out.print(" " + d);
		}
		System.out.println();

		System.out.println("Soma de divisores = " + somar(divisores));
		System.out.println(ehPrimo(divisores) ? "Primo" : "Nao primo");

		sc.close();

	}

}

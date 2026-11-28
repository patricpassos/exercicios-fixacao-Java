import java.util.Scanner;

public class LancamentoDeDados {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();
		int[] vetFrequencia = new int[13];

		for (int i = 0; i < num; i++) {
			int n = sc.nextInt();
			vetFrequencia[n]++;
		}

		int maiorFreq = 0;
		for (int i = 1; i <= 12; i++) {
			if (vetFrequencia[i] > maiorFreq) {
				maiorFreq = vetFrequencia[i];
			}
		}

		for (int i = 1; i <= 12; i++) {
			if (vetFrequencia[i] == maiorFreq) {
				System.out.print(i + " ");
			}
		}

		sc.close();

	}

}

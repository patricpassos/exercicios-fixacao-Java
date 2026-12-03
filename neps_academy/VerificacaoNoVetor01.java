import java.util.Scanner;

public class VerificacaoNoVetor01 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vetN = new int[n];

		for (int i = 0; i < vetN.length; i++) {
			vetN[i] = sc.nextInt();
		}

		int q = sc.nextInt();
		for (int i = 0; i < q; i++) {
			int x = sc.nextInt();
			boolean e = false;
			for (int j = 0; j < n; j++) {
				if (vetN[j] == x) {
					e = true;
					break;
				}
			}
			System.out.println(e ? "Sim" : "Nao");
		}

		sc.close();

	}

}

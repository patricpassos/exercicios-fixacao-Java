import java.util.Scanner;

public class CampoMinadoVetores {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];
		int[] vetResultante = new int[n];

		for (int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}

		for (int i = 0; i < vet.length; i++) {
			int x = vet[i];
			if(i > 0) {
				x += vet[i - 1];
			}
			if(i < vet.length - 1) {
				x += vet[i + 1];
			}
			vetResultante[i] = x;
		}

		for (int v : vetResultante) {
			System.out.println(v);
		}

		sc.close();

	}

}

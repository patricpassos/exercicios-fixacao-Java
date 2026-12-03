import java.util.Scanner;

public class Vetores01 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] vet = new int[10];

		for (int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}

		for (int i = 9; i >= 0; i--) {
			System.out.println(vet[i]);
		}

		sc.close();

	}

}

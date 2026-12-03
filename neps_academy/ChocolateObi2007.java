import java.util.Scanner;

public class ChocolateObi2007 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];

		for (int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}

		int p = 0;
		for (int i = 0; i < vet.length; i++) {
			p += vet[i] - 1;
		}

		System.out.println(p);

		sc.close();

	}

}

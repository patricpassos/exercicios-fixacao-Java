import java.util.Scanner;

public class PlanoDeInternet {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int megabytes = sc.nextInt();
		int meses = sc.nextInt();

		int saldo = megabytes;

		for (int i = 0; i < meses; i++) {
			int uso = sc.nextInt();
			saldo = (saldo - uso) + megabytes;
		}

		System.out.println(saldo);

		sc.close();

	}

}

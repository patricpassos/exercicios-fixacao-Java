import java.util.Locale;
import java.util.Scanner;

public class Altura {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int cont = 0;
		for (int i = 0; i < 8; i++) {
			double altura = sc.nextDouble();
			if (altura > 1.80) {
				cont++;
			}
		}

		System.out.println(cont + " jogadores encontrados");

		sc.close();

	}

}

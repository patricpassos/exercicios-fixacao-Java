import java.util.Locale;
import java.util.Scanner;

public class SupermercadoObi2019 {

	public static double precoKg(double preco, int gramas) {
		return (preco / gramas) * 1000.0;
	}

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int qtdSupermercado = sc.nextInt();

		double preco = sc.nextDouble();
		int gramas = sc.nextInt();
		double menorPreco = precoKg(preco, gramas);

		for (int i = 1; i < qtdSupermercado; i++) {
			preco = sc.nextDouble();
			gramas = sc.nextInt();
			double precoQuilo = precoKg(menorPreco, gramas);
			menorPreco = Math.min(menorPreco, precoQuilo);
		}

		System.out.printf("%.2f", menorPreco);

		sc.close();
	}

}

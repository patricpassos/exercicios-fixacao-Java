import java.util.Scanner;

public class Dieta {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int qtdRefeicoes = sc.nextInt();
		int limiteDeCaloriasMaximo = sc.nextInt();

		int caloriasIngeridas = 0;
		for (int i = 0; i < qtdRefeicoes; i++) {
			int proteina = sc.nextInt();
			int gordura = sc.nextInt();
			int carboidrato = sc.nextInt();

			caloriasIngeridas += proteina * 4 + gordura * 9 + carboidrato * 4;
		}

		System.out.println(limiteDeCaloriasMaximo - caloriasIngeridas);

		sc.close();

	}

}

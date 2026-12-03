import java.util.Scanner;

public class NumeroDeEnvelopesPj {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int primeiro = sc.nextInt();
		int maior = primeiro;
		int menor = primeiro;

		for (int i = 1; i < n; i++) {
			int e = sc.nextInt();
			maior = Math.max(maior, e);
			menor = Math.min(menor, e);
		}

		System.out.println("Maior: " + maior);
		System.out.println("Menor: " + menor);
		
		sc.close();

	}

}

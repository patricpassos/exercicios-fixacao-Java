import java.util.Scanner;

public class ZeroParaCancelarVetores {

	public static void main(String[] args) {

		// Algoritmo de dois ponteiros
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];
		int[] vetSoma = new int[n];
		int topo = 0;

		for (int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
			if (vet[i] == 0) {
				if (topo > 0) {
					topo--;
				}
			} else {
				vetSoma[topo] = vet[i];
				topo++;
			}
		}

		int soma = 0;
		for (int i = 0; i < topo; i++) {
			soma += vetSoma[i];
		}
		System.out.println(soma);

		sc.close();

	}

}

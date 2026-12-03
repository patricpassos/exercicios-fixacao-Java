import java.util.Scanner;

public class ProdutoTriploVetores {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] vet = new int[n];
		
		for(int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}
		
		long p1 =  (long) vet[n - 1] * vet[n - 2] * vet[n - 3];
		long p2 =  (long) vet[0] * vet[1] * vet[n - 1];
		long maiorProduto = Math.max(p1, p2);

		System.out.println(maiorProduto);
		
		sc.close();

	}

}

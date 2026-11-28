import java.util.Scanner;

public class BuscaSimplesNoVetor02 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[] vet = new int[10];
		
		for(int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}
		
		int x = sc.nextInt();
		int cont = 0;
		for(int i = 0; i < vet.length; i++) {
			if(x == vet[i]) {
				cont++;
			}
		}
		
		System.out.println((cont == 0 ? "Mia x" : cont));
		
		for(int i = 0; i < vet.length; i++) {
			if(x == vet[i]) {
				System.out.print(i + " ");
				
			}
		}
		
		sc.close();

	}

}

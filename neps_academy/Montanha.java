import java.util.Scanner;

public class Montanha {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int nSequencia = sc.nextInt();
		int[] vet = new int[nSequencia];
		
		for(int i = 0; i < nSequencia; i++) {
			vet[i] = sc.nextInt();
		}
		
		boolean vale = false;
		
		for(int i = 1; i <= nSequencia - 2; i++) {
			if(vet[i - 1] > vet[i] && vet[i] < vet[i + 1]) {
				vale = true;
				break;
			}
		}
		
		System.out.println(((vale) ? "S" : "N"));	
		
		sc.close();

	}

}

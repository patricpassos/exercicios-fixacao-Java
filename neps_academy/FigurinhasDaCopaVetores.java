import java.util.Scanner;

public class FigurinhasDaCopaVetores {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int c = sc.nextInt();
		int m = sc.nextInt();
		
		int[] vetC = new int[c];
		int[] vetM = new int[m];
		
		for(int i = 0; i < vetC.length; i++) {
			vetC[i] = sc.nextInt();
		}
		
		for(int i = 0; i < vetM.length; i++) {
			vetM[i] = sc.nextInt();
		}
		
		int cont = c;
		for(int i = 0; i < vetC.length; i++) {
			for(int j = 0; j < vetM.length; j++) {
				if(vetC[i]  == vetM[j]) {
					cont--;
					break;
				}
			}
		}
		System.out.println(cont + n);
		
		sc.close();

	}

}

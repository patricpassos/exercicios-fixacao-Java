import java.util.Scanner;

public class EleicaoGremioEstudantilVetores {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		int[] freq = new int[6];
		
		for(int i = 0; i < num; i++) {
			int n = sc.nextInt();
			freq[n]++;
		}
		
		int maiorFreq = 0;
		for(int i = 0; i <= freq.length; i++) {
			if(freq[i] > maiorFreq) {
				maiorFreq = freq[i];
			}
		}
		
		for(int i = 1; i <= freq.length; i++) {
			if(freq[i] == maiorFreq) {
				System.out.print(i + " ");
			}
		}
		
		sc.close();

	}

}

import java.util.Arrays;
import java.util.Scanner;

public class ListaDeChamadaVetores {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int s = sc.nextInt();
		
		String[] vetAlunos = new String[a + 1];
		
		for(int i = 0; i < vetAlunos.length; i++) {
			vetAlunos[i] = sc.nextLine();
		}
		
		Arrays.sort(vetAlunos);
		
		System.out.println(vetAlunos[s]);
		
		sc.close();
		
	}

}

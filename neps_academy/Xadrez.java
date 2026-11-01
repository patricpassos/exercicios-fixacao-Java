import java.util.Scanner;

public class Xadrez {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int linha = sc.nextInt();
		int coluna = sc.nextInt();
		
		System.out.println((linha + coluna) % 2 == 0 ? 1 : 0);
		
		sc.close();

	}

}

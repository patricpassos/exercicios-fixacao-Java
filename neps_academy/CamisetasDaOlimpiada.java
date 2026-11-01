import java.util.Scanner;

public class CamisetasDaOlimpiada {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int numPremiados = sc.nextInt();
		
		int quantidadePequenas = 0;
		int quantidadeMedia = 0;
		for(int i = 0; i < numPremiados; i++) {
			int quantidadePedidos = sc.nextInt();
			
			if(quantidadePedidos == 1) {
				quantidadePequenas++;
			} else {
				quantidadeMedia++;
			}
			
		}
		
		int producaoTamanhoPequeno = sc.nextInt();
		int producaoTamanhoMedio = sc.nextInt();
		
		if(quantidadePequenas == producaoTamanhoPequeno && quantidadeMedia == producaoTamanhoMedio) {
			System.out.println("S");
		} else {
			System.out.println("N");
		}
		
		sc.close();

	}

}

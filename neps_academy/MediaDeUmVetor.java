import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Scanner;

public class MediaDeUmVetor {
	
	public static double mediaVetores(int[] vet) {
		int soma = 0;
		for(int v : vet) {
			soma += v;
		}
		return (double) soma / vet.length;
	}
	
	public static void imprimirMedia(int[] vet) {
        double media = mediaVetores(vet);
        
        //Classe nativa do java para formatação numeros em texto formatado
        DecimalFormat df = new DecimalFormat("0.00"); // mascara de formatação
        df.setRoundingMode(RoundingMode.DOWN); // arredonda em direção ao zero TRUNCA
        
        System.out.println(df.format(media));
    }

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];

		for (int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}
		
		imprimirMedia(vet);

		sc.close();

	}

}

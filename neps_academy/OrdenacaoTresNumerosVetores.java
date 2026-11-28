import java.util.Arrays;
import java.util.Scanner;

class Ordenacao{
	
	private int[] numbers;

	public Ordenacao(int[] numbers) {
		this.numbers = numbers;
	}

	public int[] getNumbers() {
		return numbers;
	}

	public void sort() {
		Arrays.sort(numbers);
	}

}

public class OrdenacaoTresNumerosVetores {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[] vet = new int[3];
		
		for(int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}
		
		Ordenacao ordem = new Ordenacao(vet);
		ordem.sort();
		for(int num : ordem.getNumbers()) {
			System.out.println(num);
		}
		
		sc.close();

	}

}

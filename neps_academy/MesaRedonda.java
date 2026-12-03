import java.util.Scanner;

public class MesaRedonda {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		int b = sc.nextInt();

		int cadeiraAna = a % 3;
		int cadeiraBeatriz = b % 3;

		if (cadeiraBeatriz == cadeiraAna) {
			cadeiraBeatriz = (cadeiraBeatriz + 1) % 3;
		}

		int cadeiraCarolina = 3 - cadeiraAna - cadeiraBeatriz;

		System.out.println(cadeiraCarolina);

		sc.close();

	}

}

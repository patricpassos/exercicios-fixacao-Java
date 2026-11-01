import java.math.BigInteger;
import java.util.Scanner;

public class CriterioDeDivisibilidade03 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		BigInteger n = new BigInteger(sc.next());
		
		String resultado = n.mod(BigInteger.valueOf(11)).equals(BigInteger.ZERO) ? "S" : "N";
		
		System.out.println(resultado);
		
		sc.close();

	}

}

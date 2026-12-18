package listas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class AtualizarElementoDoArrayList05 {

	public static void main(String[] args) {

		List<String> lista = new ArrayList<>();
		lista.add("Laranja");
		lista.add("Vermelho");
		lista.add("Verde");
		lista.add("Laranja");
		lista.add("Branco");
		lista.add("Preto");
		lista.add("Laranja");

		System.out.println(lista);

		System.out.println("\nMODIFICAÇÃO DE LISTA: .set()");
		lista.set(2, "Amarelo");
		System.out.println(lista);

		System.out.println("\nSUBSTITUIÇÃO DE VARIAS OCORRENCIAS");
		String cor = "laranja";

		System.out.println("\n01 - SUBSTITUIÇÃO POR: nova lista com substituição sem indice .map(OBJ para OBJ: aceita condicional para validação");
		List<String> listaA = lista.stream().map(c -> c.equalsIgnoreCase(cor) ? "LILAS" : c).toList();
		System.out.println(listaA);

		System.out.println("\n02 - SUBSTITUIÇÃO POR: indice com impressão parcial forEach(aceita a atualização com .set()");
		IntStream.range(0, lista.size()).filter(i -> lista.get(i).equalsIgnoreCase(cor))
				.forEach(i -> lista.set(i, "LILAS"));
		System.out.println(lista);

		System.out.println("\n03 - SUBSTITUIÇÃO POR: indice com impressão direta .ifPresentOrElse({ aceita atualização .set, sysout e caso a cor não exista!})");
		IntStream.range(0, lista.size()).filter(i -> lista.get(i).equalsIgnoreCase(cor)).findAny()
				.ifPresentOrElse(i -> {
					lista.set(i, "LILAS");
					System.out.println(lista);
				}, () -> System.out.println("Lista vazia")

				);

		System.out.println("\n04 - SUBSTITUIÇÃO POR LAMBDA: replaceAll(condicional ternaria)");
		lista.replaceAll(x -> x.equalsIgnoreCase(cor) ? "LILAS" : x);
		System.out.println(lista);

		System.out.println("\nSUBSTITUIÇÃO POR CONDICIONAL: map( ternario )");
		List<String> listaB = lista.stream().map(x -> x.length() == 8 ? "Azul" : x).toList();
		System.out.println("\n" + listaB);

		System.out.println("\nATUALIZAÇÃO DA LISTA COM O INDICE");
		lista.add("Rosa");
		IntStream.range(0, lista.size()).forEach(i -> lista.set(i, lista.get(i) + " (Índice: " + i + ")"));
		System.out.println(lista);

	}

}

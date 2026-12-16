package listas;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.IntStream;

public class InterarSobreElementos_02 {

	public static void main(String[] args) {

		List<String> lista = new ArrayList<>();
		lista.add("Vermelho");
		lista.add("Verde");
		lista.add("Laranja");
		lista.add("Branco");
		System.out.println("INTERAÇAO COM FOR-EACH");
		for (String cores : lista) {
			System.out.print(cores + " ");
		}

		ListIterator<String> cores = lista.listIterator(lista.size());
		System.out.println("\n\nORDEM INVERSA: ListIterator");
		while (cores.hasPrevious()) {
			System.out.print(cores.previous() + " ");
		}

		System.out.println("\n\nINTERAÇÃO NA LISTA COM OS INDICES: forEach()");
		IntStream.range(0, lista.size()).forEach(c -> System.out.println(c + " " + lista.get(c)));

		System.out.println("\nINTERAÇÃO NA LISTA COM UM FILTRO: for-each");
		String letra = "v";
		for (String cor : lista) {
			if (cor.contains(letra.toUpperCase())) {
				System.out.println(cor);
			}
		}

		System.out.println("\nINTERAÇÃO NA LISTA COM O TAMANHO DA STRING");
		lista.forEach(coresTamanho -> System.out.println("Nome: " + coresTamanho + " -> " + coresTamanho.length()));

	}

}

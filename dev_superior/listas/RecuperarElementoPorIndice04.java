package listas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;


public class RecuperarElementoPorIndice04 {

	public static void main(String[] args) {

		List<String> lista = new ArrayList<>();
		lista.add("Vermelho");
		lista.add("Verde");
		lista.add("Laranja");
		lista.add("Branco");
		lista.add("Preto");
		lista.add("Azul");

		System.out.println("RECUPERÇÃO DE ELEMENTOS DA LISTA POR INDICE");
		System.out.println(lista);
		String cor = lista.get(0);
		System.out.println("Primeiro Elemento: " + cor);

		cor = lista.get(2);
		System.out.println("Terceiro Elemento: " + cor);

		System.out.println("\nELEMENTO EM UM INDICE ESPECIFICO");
		int indice = 3;

		try {
		    String c = lista.get(indice);
		    System.out.println(c);
		} catch (IndexOutOfBoundsException e) {
		    System.err.println("INDICE INVÁLIDO: " + e.getMessage());
		}

		System.out.println("\nBUSCA DE ELEMENTOS EM UMA ARRAYDE INDICE");
		int[] vet = { 0, 2, 4 };
		for (int i : vet) {
			if (i >= 0 && i < lista.size()) {
				System.out.println(lista.get(i));
			}
		}
		// Arrays.stream(vet).filter(x -> x >= 0 && x <
		// lista.size()).mapToObj(lista::get).forEach(System.out::println);

		System.out.println("\nBUSCA DE ELEMENTOS EM UM INDICE: STREAMS");
		int i = 2;
		Optional<String> indice02 = IntStream.range(0, lista.size()).filter(x -> x == i).mapToObj(lista::get).findFirst();
		System.out.println(indice02.isPresent() ? indice02.get() : "Índice não encontrado");

		System.out.println("\nULTIMO ELEMENTO DA LISTA");
		IntStream.range(0, lista.size()).filter(x -> x == lista.size() - 1).mapToObj(lista::get).findFirst()
				.ifPresentOrElse(ultimo -> System.out.println("Cor: " + ultimo + " Tamanho: " + ultimo.length()), 
									 () -> System.out.println("Lista vazia"));
		
	}

}

package listas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CriarEImprimirArrayList {

	public static void main(String[] args) {

		List<String> lista = new ArrayList<>();
		lista.add("Vermelho");
		lista.add("Verde");
		lista.add("Laranja");
		lista.add("Branco");
		lista.add("Preto");

		lista.stream().forEach(cor -> System.out.print(cor + " "));

		// Escreva um programa em Java para criar um ArrayList de cores, adicionar
		// duplicatas, removê-las e imprimir a coleção de cores únicas.
		List<String> copiaListaA = new ArrayList<>(lista);
		copiaListaA.add("Preto");
		copiaListaA.add("Laranja");

		List<String> filtro = copiaListaA.stream().distinct().toList();
		System.out.println("\n\nFILTRO DUPLICADAS");
		System.out.println(filtro);

		// Escreva um programa em Java para criar um ArrayList de cores, ordená-las em
		// ordem alfabética inversa e imprimir a coleção resultante.
		List<String> copiaListaB = new ArrayList<>(lista);
		copiaListaB.sort(Comparator.reverseOrder());
		System.out.println("\nORDEM ALFABETICA INVERSA");
		System.out.println(copiaListaB);

		// Escreva um programa em Java para criar um ArrayList de cores e usar uma
		// expressão lambda para filtrar as cores que contêm uma substring específica
		// antes de imprimi-las.
		List<String> copiaListaC = new ArrayList<>(lista);
		String busca = "Verde";
		System.out.println("\nFILTRO DE CORES");
		copiaListaC.stream().filter(cor -> cor.contains(busca)).forEach(System.out::println);

		// Escreva um programa em Java para criar um ArrayList de cores, converter todos
		// os nomes de cores para o formato "title case" usando streams e, em seguida,
		// imprimir a lista.
		List<String> copiaListaD = new ArrayList<>(lista);
		copiaListaD.replaceAll(String::toLowerCase);

		List<String> cores = copiaListaD.stream()
				.map(nome -> nome.substring(0, 1).toUpperCase() + nome.substring(1).toLowerCase()).toList();
		System.out.println("\nCORES FORMATADOS");
		System.out.println(cores);

	}

}

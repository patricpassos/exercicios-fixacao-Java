package listas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RemoverElementosDaLista06 {

	public static void main(String[] args) {
		
		List<String> listaA = new ArrayList<>();
		listaA.add("Vermelho");
		listaA.add("Verde");
		listaA.add("Laranja");
		listaA.add("Branco");
		listaA.add("Preto");
		
		System.out.println("LISTA ORIGINAL");
		System.out.println(listaA);
		
		System.out.println("\nREMOVENDO ELEMENTO: REMOVER TERCEIRO ELEMENTO");
		List<String> listaB = new ArrayList<>(listaA);
		listaB.remove(3);
		System.out.println(listaB);
		
		System.out.println("\nREMOÇÃO E TRATAMENTO DE DADOS NA LISTA");
		List<String> listaC = new ArrayList<>(listaA);
		
		//O .limit(numero) substitui o intStream IntStream.range(0, listaC.size()).filter(i -> i < 2).mapToObj(listaC::get).
		List<String> novaListaLimit = listaC.stream().limit(2).collect(Collectors.toCollection(ArrayList::new));
		try {
			novaListaLimit.remove(2);
			System.out.println(novaListaLimit);
		} catch (IndexOutOfBoundsException e) {
			System.err.println("Error: a posição do elemento não existe!");
		}
		
		System.out.println("\nREMOÇÃO A CADA TRES ELEMENTOS DA LISTA");
		List<String> listaD = new ArrayList<>(listaA);
		listaD.add("Azul");
		listaD.add("Lilas");
		listaD.add("Cinza");
		listaD.add("Prata");
		listaD.add("Rosa");
		System.out.println(listaD);
		
		for (int i = 2; i < listaD.size(); i += 2) {
			listaD.remove(i);
		}
		System.out.println(listaD);
		
		//o .peek(x -> System.out.println("Passou aqui: " + x)) ajuda a debbugar os streams
		/*List<String> listaFinal = IntStream.range(0, listaD.size())
			    .peek(i -> System.out.println("1. Entrou índice: " + i + " (" + listaD.get(i) + ")"))
			    .filter(i -> (i + 1) % 3 != 0)
			    .peek(i -> System.out.println("   2. Sobreviveu ao filtro: " + i))
			    .mapToObj(listaD::get)
			    .peek(cor -> System.out.println("      3. Virou String: " + cor))
			    .toList();

		System.out.println("\nLista Final: " + listaFinal);*/
		
		System.out.println("\nFILTRO DE ELEMENTO NO INDICE");
		List<String> listaE = new ArrayList<>(listaA);
		List<String> listaFiltroIndice02 = IntStream.range(0, listaE.size()).filter(x -> x != 2).mapToObj(listaE::get).collect(Collectors.toCollection(ArrayList::new));
		System.out.println(listaFiltroIndice02);

	}

}

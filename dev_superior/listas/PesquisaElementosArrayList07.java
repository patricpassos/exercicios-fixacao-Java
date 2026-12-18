package listas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class PesquisaElementosArrayList07 {

	public static void main(String[] args) {

		List<String> listaA = new ArrayList<>();
		listaA.add("Vermelho");
		listaA.add("Verde");
		listaA.add("Laranja");
		listaA.add("Branco");
		listaA.add("Preto");
		System.out.println("LISTA ORIGINAL");
		System.out.println(listaA);

		System.out.println("\nPESQUISA DE ELEMENTO COM CONDICIONAL");
		System.out.println((listaA.contains("Vermelho")) ? "Elemento encontrado" : "Não existe na coleção");

		System.out.println("\nBUSCA BINARIA ORDENADA");
		List<String> listaOrdenada = listaA.stream().sorted(Comparator.naturalOrder()).toList();
		System.out.println(listaOrdenada);
		int indice = Collections.binarySearch(listaOrdenada, "Preto", String.CASE_INSENSITIVE_ORDER);
		System.out.println(indice >= 0 ? "Indice encontrado: " + indice : "Elemento não econtrado na lista");

		System.out.println("\nBUSCA IGNORANDO MAIUSCULO E MINUSCULO");
		String corProcurada = "bRAnCo";
		boolean teste = listaA.stream().anyMatch(x -> x.equalsIgnoreCase(corProcurada));
		System.out.println((teste) ? "Elemento encontrado" : "Elemento não encontrado");
		
		System.out.println("***VERSÃO COM STREAMS***");
		String resultado = listaA.stream()
				.filter(cor -> cor.equalsIgnoreCase(corProcurada))
				.findFirst()
				.map(cor -> "Elemento encontrado: " + cor) // Só executa se achar
				.orElse("Elemento não encontrado");
		System.out.println(resultado);

		System.out.println("\nBUSCAR ELEMENTO NA LISTA E RETORNAR SEU INDICE");
		String corDeBusca = "Laranja";
		System.out.println("COR: " + corDeBusca + "\nINDICE: " + buscadorDeIndice(listaA, corDeBusca));
		
		System.out.println("***VERSÃO COM STREAMS***");
		int indiceEncontrado = IntStream.range(0, listaA.size()).filter(i -> listaA.get(i).equalsIgnoreCase(corDeBusca)).findFirst().orElse(-1);
		System.out.println(indiceEncontrado);
		
		System.out.println("\nBUSCA DE MULTIPLAS OCORRENCIA DE UM ELEMENTO");
		List<String> listaB = new ArrayList<>(listaA);
		listaB.add("Branco");
		//listaB.add("Rosa");
		listaB.add("Azul");
		listaB.add("Branco");
		listaB.add("Prata");
		listaB.add("Rosa");
		System.out.println(listaB);
		
		String elemento = "Branco";
		System.out.println("\nINDICES");
		IntStream.range(0, listaB.size()).filter(i -> listaB.get(i).equalsIgnoreCase(elemento)).forEach(i -> System.out.println("Índice encontrado: " + i));
		
		System.out.println("\nLISTA COM VALORES DOS INDICES DO ELEMENTO BRANCO");
		List<Integer> indiceElemento = IntStream.range(0, listaB.size()) // Tipo int primitvo
			    .filter(x -> listaB.get(x).equalsIgnoreCase(elemento))
			    .boxed() // Converte IntStream (int) -> Stream<Integer> (Integer) empacota cada índice em um objeto Integer.
			    .toList();
		System.out.println(indiceElemento);

	}
	
	//Metodo para buscar o indice
	public static int buscadorDeIndice(List<String> listaDeCores, String cor) {
		for (int i = 0; i < listaDeCores.size(); i++) {
			if (listaDeCores.get(i).equalsIgnoreCase(cor)) {
				return i;
			}
		}

		return -1;
	
	}

}

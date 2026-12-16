package listas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InserirElementoNaLista03 {

	public static void main(String[] args) {
		
		List<String> lista = new ArrayList<>();
		lista.add("Vermelho");
		lista.add("Verde");
		lista.add("Laranja");
		lista.add("Branco");
		lista.add("Preto");
		
		System.out.println("INSERINDO DADOS NA LISTA COM INDICE");
		System.out.println(lista);
		lista.add(0, "Rosa");
		lista.add(5, "Amarelo");
		System.out.println(lista);
		
		List<String> marcas = new ArrayList<>();
		marcas.add("Mercur");
		marcas.add("Creta Color");
		marcas.add("Faber Castell");
		marcas.add("Labra");
		
		marcas.addAll(0, lista);
		System.out.println("\nINSERINDO DADOS: addAll()");
		System.out.println(marcas);
		
		System.out.println("\nVALIDAÇÃO DE ITENS EM UMA POSIÇÃO");
		String novoElmento = "cinzA";
		lista.add(0, novoElmento.substring(0, 1).toUpperCase() + novoElmento.substring(1).toLowerCase());
		boolean iseridoNovaCor = lista.get(0).equalsIgnoreCase(novoElmento);
		System.out.println((iseridoNovaCor) ? "INSERIDO NA POSIÇÃO 0" : "FALHA NA INSERÇÃO");
		System.out.println(lista);
		
		System.out.println("\nLISTA ROTACIONADA: Collections");
		String novaCor = "Lilas";
		lista.add(0, novaCor);
		System.out.println(lista);
		//Collections.rotate(lista, -1);
		Collections.reverse(lista);
		//System.out.println(lista);
		System.out.println(lista);
		
		
		
	}

}

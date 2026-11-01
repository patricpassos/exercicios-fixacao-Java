import java.util.Scanner;

class RelatorioCompetidores{
	
	private int[] pontuacoes;
	private int quantidadeConvidados;
	
	public RelatorioCompetidores(int pontuacoes) {
		this.pontuacoes = new int[pontuacoes * 2];
	}
	
	public void adicionarParticipantes(int i, int pontuacaoPrimeiraEtapa, int pontuacaoSegundaEtapa) {
		int p1 = i * 2;
		int p2 = p1 + 1; 
		this.pontuacoes[p1] = pontuacaoPrimeiraEtapa;
		this.pontuacoes[p2] = pontuacaoPrimeiraEtapa;
	}
	
	public void totalConvidados(int pontuacaoMinima) {
		for(int i = 0; i < pontuacoes.length / 2; i++) {
			int p1 = i * 2;
			int p2 = p1 + 1;
			int pontuacaoTotal =  pontuacoes[p1] + pontuacoes[p2];
			
			if(pontuacaoTotal >= pontuacaoMinima) {
				quantidadeConvidados++;
			}
		}
	}
	
	@Override
	public String toString() {
		return String.format("Alunos convidados: %d", quantidadeConvidados);
	}
}

public class Obi {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numCompetidores = sc.nextInt();
		int pontuacaoMinima = sc.nextInt();
		
		RelatorioCompetidores competidores = new RelatorioCompetidores(numCompetidores);
		
		for (int i = 0; i < numCompetidores; i++) {
			int pontuacaoPrimeiraEtapa = sc.nextInt();
			int pontuacaoSegundaEtapa = sc.nextInt();
			competidores.adicionarParticipantes(i, pontuacaoPrimeiraEtapa, pontuacaoSegundaEtapa);
		}
		
		competidores.totalConvidados(pontuacaoMinima);
		System.out.println(competidores);
	
		sc.close();

	}

}

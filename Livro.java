package model;

public class Livro {
	
	private String nome = "A Metamorfose";
	private String autor = "Franz Kafka";
	private String anoLancamento = "1915";
	private String editora = "Intrinseca";
	private int qtePaginas = 110;
	
	public void ler () {
		System.out.println("Lendo...");
	}
	
	public void escreverResumo() {
		System.out.println("Escrevendo resumo...");
	}
	
	public void alterarEditora (String novaEditora) {
		System.out.println("A nova editora de " +nome+ " agora e a " + novaEditora+ ".");
		editora = novaEditora;
	}
	

}

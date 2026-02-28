package model;

public class Cachorro {
	
	private String nome = "Pipoca";
	private String raça = "Golden";
	private double altura = 0.55;
	private double peso = 34;
	private boolean castrado = false;
	
	public void mudarNome (String novoNome) {
		System.out.println(nome+ " agora  se chama " +novoNome);
		nome = novoNome;
	}
	
	public void pesar () {
		System.out.println("Pesando...");
	}
	
	public void realizarCastracao () {
		castrado = true;
		System.out.println(nome+ " agora esta castrado.");
	}

}

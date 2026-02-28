package main;

import model.Livro;
import model.ClienteBanco;
import model.Cachorro;

public class Principal {

	public static void main(String[] args) {
		
		Livro livro = new Livro();
		livro.alterarEditora("Penguin");
		Livro livro2 = new Livro();
		livro2.escreverResumo();
		
		ClienteBanco clienteBanco = new ClienteBanco();
		clienteBanco.depositar(150);
		ClienteBanco clienteBanco2 = new ClienteBanco();
		clienteBanco2.sacar(500);
		
		
		Cachorro cachorro = new Cachorro();
		cachorro.mudarNome("Rex");
		Cachorro cachorro2 = new Cachorro();
		cachorro2.realizarCastracao();

	}

}

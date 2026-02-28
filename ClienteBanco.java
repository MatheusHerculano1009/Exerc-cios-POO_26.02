package model;

public class ClienteBanco {
	
	private String nome = "Pedro";
	private String cpf = "123.456.789-10";
	private int idade = 33;
	private double saldo = 2000;
	private boolean clientePremium = false;

	
	public void sacar (double valor) {
		saldo = saldo - valor;
		System.out.println("VALOR SALDO: R$ " +saldo);
	}
	
	public void depositar (double valor) {
		saldo = saldo + valor;
		System.out.println("VALOR SALDO: R$ " +saldo);
	}
	
	public void solicitarEmprestimo () {
		System.out.println("Solicitando emprestimo...");
	}
}

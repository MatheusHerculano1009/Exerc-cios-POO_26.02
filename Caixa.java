package model;

public class Caixa {
	
	private double saldo;
	
	public double venda (double ... valorProduto) {
		for (double i : valorProduto) {
			saldo += i;
		}
		return saldo;
	}
}

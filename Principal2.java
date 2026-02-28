package main;

import javax.swing.JOptionPane;

import model.Caixa;

public class Principal2 {

	public static void main(String[] args) {
		
		Caixa caixa = new Caixa();
		double valorProduto = 50;
		double valorProduto2 = 100;
		double valorProduto3 = 150;
		System.out.print("Saldo do caixa: ");
		System.out.println(caixa.venda(valorProduto));
		
		System.out.print("Saldo do caixa: ");
		System.out.println(caixa.venda(valorProduto, valorProduto2));
		
		System.out.print("Saldo do caixa: ");
		System.out.println(caixa.venda(valorProduto, valorProduto2, valorProduto3));

		
	}

}

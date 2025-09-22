package Laboratorio1;

public class Item {
	
	private String nome_item;
	private double valor_item;
	
	public Item(String nome, double valor) {
		this.nome_item = nome;
		this.valor_item = valor;
	}
	
	public String getNome_item() {
		return nome_item;
	}

	public double getValor_item() {
		return valor_item;
	}
	
	
}

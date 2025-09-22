package Laboratorio1;

import java.util.ArrayList;

public class Pedido {

	public static int id_cont;
	private int id_pedido;
	private String nome_cliente;
	private  ArrayList<Item> itens_pedido = new ArrayList<Item>();
	private double valor_total;
	
	public Pedido(String nome_cliente) {
		
		id_cont++;
		this.nome_cliente = nome_cliente;
		this.id_pedido = id_cont;
	}

	public String getNome_cliente() {
		return nome_cliente;
	}

	public void setNome_cliente(String nome_cliente) {
		this.nome_cliente = nome_cliente;
	}
	
	public int getId_pedido() {
		return id_pedido;
	}
	
	public void adicionarItem(String nome_item, double valor_item) {
        itens_pedido.add(new Item(nome_item, valor_item));
    }
    
    public void valor_total_pedido() {
    	
    	this.valor_total = 0;
    	
    	for(Item i : itens_pedido) {
    		this.valor_total+= i.getValor_item(); 
    	}
    	
    }
    
    public double getValor_total() {
		return this.valor_total;
	}
    
    public void resumo_pedido() {
    	
    	this.valor_total_pedido();
    
    	System.out.println("\n===================================================================");
    	System.out.println(" ");
    	System.out.println("Pedido N°: " + this.getId_pedido());
    	System.out.println("Cliente: " + this.getNome_cliente());
    	System.out.println("----------------------------");
    	System.out.println("<<<<< Itens do pedido >>>>>");
    	System.out.println("----------------------------");
    	for(Item i : itens_pedido) {
        	System.out.println("- " + i.getNome_item() + ": " + "R$ " + i.getValor_item());

    	}
    	
    	System.out.println("_____________________________________________________________");
    	System.out.println(" ");
    	System.out.println("Valor total: R$ " + this.getValor_total());
    	System.out.println(" ");
    }
	
} 

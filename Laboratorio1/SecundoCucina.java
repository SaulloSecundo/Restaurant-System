package Laboratorio1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class SecundoCucina {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
		int acao_cliente;
		String nome_cliente;
		String nome_item;
		double valor_item;
		boolean menu = true;
		
		System.out.println("<<<<< SEJA BEM VINDO AO SECUNDO CUCINA!>>>>>");
		System.out.println("____________________________________________");
		System.out.println("Para começar, selecione uma das opções abaixo:");
		
		
		while(menu) {
			System.out.println(" ");
			System.out.println("1. REGISTRAR PEDIDO\n"
					 + "2. REMOVER PEDIDO\n"
					 + "3. LISTAR PEDIDO\n"
					 + "4. SAIR\n");
			
			System.out.println("O que deseja realizar neste momento (1,2,3 ou 4)?");
			acao_cliente = leitor.nextInt();
			
			leitor.nextLine();
			
			switch(acao_cliente) {
			
				case 1:
					System.out.println("Informe o seu nome:");
					nome_cliente = leitor.nextLine();
					
					Pedido p = new Pedido(nome_cliente);
					
					int n_itens = 1;
					char stop;
					
					do {
	
						System.out.println("Informe o nome do " + n_itens + "° " + "item:");
						nome_item = leitor.nextLine();
						
						System.out.println("Informe o valor do " + n_itens + "° " + "item:");
						valor_item = leitor.nextDouble();
						leitor.nextLine();
						
						p.adicionarItem(nome_item, valor_item);
						
						System.out.println("Deseja adicionar mais um item (Y/N)?");
						String linha = leitor.nextLine().trim();
						
						if (!linha.isEmpty()) {
						    stop = Character.toUpperCase(linha.charAt(0));
						} else {
						    stop = 'N'; // valor padrão se o usuário só apertar Enter
						}
						
						n_itens++;
					
					}while(stop == 'Y');
					
					pedidos.add(p);
					
					System.out.println("---------------------- RESUMO DO PEDIDO ------------------------");
					p.resumo_pedido();
					
					break;
				
				case 2: 
					System.out.println("Informe o número do pedido que deseja remover:");
					int num_pedido = leitor.nextInt();
					
					boolean id_existe = pedidos.removeIf(pedido -> pedido.getId_pedido() == num_pedido);
					
					if(id_existe) {
						System.out.println("Pedido removido com sucesso!");
					}else {
						System.out.println("o pedido que você tentou remover não foi encontrado.");
					}
					
					break;
					
				case 3:
					pedidos.sort(Comparator.comparingInt(Pedido::getId_pedido));
					
					
					System.out.println("===================================================================");
					System.out.println(" ");
					System.out.println("<<<<<<<<<<<<<<<<< RESTAURANTE SECUNDO CUCINA >>>>>>>>>>>>>>>>>");
					System.out.println(" ");
					System.out.println("===================================================================");
					System.out.println(" ");
					System.out.println("--------------------- PEDIDOS EFETUADOS ---------------------");
					System.out.println(" ");
					
					for(Pedido pedido : pedidos) {
						pedido.resumo_pedido();
					}
					
					break;
					
				case 4:
					System.out.println("==================================================================");
					System.out.println("                     OBRIGADO PELA PREFERÊNCIA                     ");
					System.out.println("==================================================================\n");
					
					
					System.out.println("Agradecemos a visita!");
					menu = false;
		            break;
		            
		        default:
		        	System.out.println("Opção inválida! Escolha uma das opções disponíveis: ");
		        	
			}
			
	
		}
	}
}
package AgendaContatos;

import java.util.HashSet;
import java.util.Set;

public class AgendaContatos {
	
	private Set<Contato> contatoSet;
	
	public AgendaContatos() {
		this.contatoSet = new HashSet<>();
	}

	public void adicionarContato(String nome, int numero) {
		contatoSet.add(new Contato(nome, numero));
	}
	
	public void exibirContatos() {
		System.out.println(contatoSet);
	}
	
	
	//MEtodo retorna pesquisa com nomes compostos, mas sendo somente o primeiro igual (startsWith)
	public Set<Contato> pesquisarPorNome(String nome){
		Set<Contato> contatosPorNome = new HashSet<>();
		for(Contato c : contatoSet) {
			if(c.getNome().startsWith(nome)) {
				contatosPorNome.add(c);
			}
		}
		return contatosPorNome;
	}
	
	public Contato atualizarNumeroContato(String nome, int novoNumero) {
		Contato contatoAtualizado = null;
		for(Contato c : contatoSet) {
			if(c.getNome().equalsIgnoreCase(nome)) {
				c.setNumero(novoNumero);
				contatoAtualizado = c;				
				break;
			}
		}
		return contatoAtualizado;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AgendaContatos agendaContatos = new AgendaContatos();
		
		agendaContatos.exibirContatos();
		
		agendaContatos.adicionarContato("Renan", 123456);
		agendaContatos.adicionarContato("Renan", 0);
		agendaContatos.adicionarContato("Renan Felipe", 111111);
		agendaContatos.adicionarContato("Renan DIO", 999102639);
		agendaContatos.adicionarContato("Mayara", 111111);
		
		agendaContatos.exibirContatos();
		
		System.out.println(agendaContatos.pesquisarPorNome("Renan"));
		
		System.out.println("Contato Atualizado" + agendaContatos.atualizarNumeroContato("Mayara", 991144900));
		
		
	}

}

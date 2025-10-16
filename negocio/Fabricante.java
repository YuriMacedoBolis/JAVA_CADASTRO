package negocio;

import java.util.ArrayList;
import java.util.Collection;

public class Fabricante {
	private String nome = "";
	

	public Fabricante(String nome) {
		super();
		this.nome = nome;
	}

	public Fabricante() {
		super();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public static Collection<Fabricante> getTodos()throws Exception{
		ArrayList<Fabricante> colecao = new ArrayList<Fabricante>();
		colecao.add(new Fabricante("Audi"));
		colecao.add(new Fabricante("BMW"));
		colecao.add(new Fabricante("Chevrolet"));
		colecao.add(new Fabricante("Ford"));
		colecao.add(new Fabricante("Hyunday"));
		colecao.add(new Fabricante("Jaguar"));
		colecao.add(new Fabricante("Lamborghini"));
		colecao.add(new Fabricante("Wolkswagen"));
		
		return colecao;
	}
}

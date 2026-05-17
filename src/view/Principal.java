package view;

import controller.TabelaApartamentos;
import model.Morador;

public class Principal {
	public static void main(String[] args) {
		

		TabelaApartamentos tabela = new TabelaApartamentos();
		
		Morador m = new Morador();
		m.setnApartamento(101);
		m.setNome("Luiz");
		m.setModelo("Volkswagen");
		m.setCor("Preto");
		m.setPlaca("ABCD-EFGH");
		
		Morador m2 = new Morador();
		m2.setNome("Luiz");
		
		Morador m3 = new Morador();
		m3.setNome("Marcos");
		m3.setnApartamento(102);
		m3.setModelo("Kwid");
		m3.setCor("Branco");
		m3.setPlaca("IJKL-MNOP");
		
		Morador m4 = new Morador();
		m4.setNome("Fernando");
		m4.setnApartamento(701);
		m4.setCor("Vermelho");
		m4.setModelo("BYD");
		m4.setPlaca("QRST-UVWX");
		
		
		
		tabela.adicionar(m);
		tabela.adicionar(m3);
		tabela.adicionar(m4);
		
		try {
			System.out.println("consulta morador 2: "+tabela.consultar(m2));
			System.out.println("");
			tabela.remover(m);
			System.out.println("consulta morador 3: "+tabela.consultar(m3));
			System.out.println("");
			tabela.listarMoradores(1);
			tabela.listarMoradores(7);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.err.println(e.getMessage());
		}
	}
}

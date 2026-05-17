package controller;

import br.aluno.LuizFernando.ListaGenerica.ListaEncadeada;
import model.Morador;

public class TabelaApartamentos {

	ListaEncadeada<Morador>[] tabelaApartamentos;

	@SuppressWarnings("unchecked")
	public TabelaApartamentos() {
		tabelaApartamentos = new ListaEncadeada[10];
		inicializar();

	}

	private void inicializar() {
		int tamanho = tabelaApartamentos.length;
		for (int i = 0; i < tamanho; i++) {
			tabelaApartamentos[i] = new ListaEncadeada<Morador>();
		}
	}

	public void adicionar(Morador morador) {
		int posicao = morador.hashCode();
		ListaEncadeada<Morador> lista = tabelaApartamentos[posicao];
		lista.addFirst(morador);
	}

	public Morador consultar(Morador morador) throws Exception {
		int posicao = morador.hashCode();
		ListaEncadeada<Morador> lista = tabelaApartamentos[posicao];
		int tamanho = lista.size();
		for (int i = 0; i < tamanho; i++) {
			Morador m = lista.get(i);
			if (m.getNome().equals(morador.getNome())) {
				morador.setnApartamento(m.getnApartamento());
				morador.setNome(m.getNome());
				morador.setModelo(m.getModelo());
				morador.setCor(m.getCor());
				morador.setPlaca(m.getPlaca());
				break;
			}
		}
		if (morador.getnApartamento() == 0) {
			throw new Exception("Nao encontrado!");
		}

		return morador;
	}

	public void remover(Morador morador) throws Exception {
		int posicao = morador.hashCode();
		int tamanho = tabelaApartamentos[posicao].size();
		for (int i = 0; i < tamanho; i++) {
			Morador m = (Morador) tabelaApartamentos[posicao].get(i);
			if (m.getNome().equals(morador.getNome())) {
				tabelaApartamentos[posicao].remove(i);
				break;
			}
		}
	}

	public void listarMoradores(int nAndar) {
		ListaEncadeada<Morador> lista = tabelaApartamentos[nAndar - 1];
		for (int j = 0; j < lista.size(); j++) {
			try {
				System.out.println(lista.get(j));
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}

	}

}

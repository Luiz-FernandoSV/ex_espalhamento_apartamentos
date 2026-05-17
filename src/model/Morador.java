package model;

import java.util.Objects;

public class Morador {
	private int nApartamento;
	private String nome;
	private String modelo;
	private String cor;
	private String placa;
	
	public Morador(int nApartamento, String nome, String modelo, String cor, String placa) {
		this.nApartamento = nApartamento;
		this.nome = nome;
		this.modelo = modelo;
		this.cor = cor;
		this.placa = placa;
	}
	
	public Morador() {
		
	}

	public int getnApartamento() {
		return nApartamento;
	}

	public void setnApartamento(int nApartamento) {
		this.nApartamento = nApartamento;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}
	
	@Override
	public int hashCode() {
		if(this.nApartamento == 0) {
			return 0;
		}
		
		return (nApartamento / 100) - 1;
		
	}
	
	@Override
	public String toString() {
		return "Nome: "+this.nome+ " | Apartamento: "+this.nApartamento + " | Placa: "+this.placa +" | Cor: "+this.cor+" | Modelo: "+this.modelo;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		if(obj == null) {
			return false;
		}
		if(getClass() != obj.getClass()) {
			return false;
		}
		Morador other = (Morador) obj;
		return Objects.equals(nome, other.nome);
	}
}

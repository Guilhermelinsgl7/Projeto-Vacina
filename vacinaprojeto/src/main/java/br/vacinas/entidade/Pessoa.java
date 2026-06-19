package br.vacinas.entidade;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass 

public abstract class Pessoa  implements Serializable {
	@Id
	 
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	 
	private Long id; 
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(length = 50, nullable = false) 
	protected String nome;		 
	@Column(length = 50, nullable = false)
	protected String sexo;
	@Column(length = 50, nullable = false)
	protected String idade;
	@Column(length = 50, nullable = false)
	protected String cpf;

	public String getCpf() { 
		return cpf;
	}
	public void setCpf(String cpf) { 
		this.cpf = cpf;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String getIdade() {
		return idade;
	}
	public void setIdade(String idade) {
		this.idade = idade;
	}
}
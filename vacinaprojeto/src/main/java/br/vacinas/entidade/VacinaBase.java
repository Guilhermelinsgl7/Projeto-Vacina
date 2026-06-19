package br.vacinas.entidade;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.MappedSuperclass;
import javax.persistence.OneToOne;
@MappedSuperclass 

public abstract class VacinaBase implements Serializable {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private Long id; 
	@Column(length = 50, nullable = false) 
	protected String nome;		 
	@Column(length = 50, nullable = false)
	protected String reagente;
	@Column(length = 50, nullable = false)
	protected String material;
	@Column(length = 50, nullable = false)
	protected String dose;

	public String getReagente() { 
		return reagente;
	}
	public void setReagente(String reagente) { 
		this.reagente = reagente;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getDose() {
		return dose;
	}
	public void setDose(String dose) {
		this.dose = dose;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
}

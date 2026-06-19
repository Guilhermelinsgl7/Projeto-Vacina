package br.vacinas.entidade;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@SuppressWarnings("serial")
@Entity
@Table(name = "vacina")
public class Vacina extends VacinaBase {
	
	
	public Vacina(String nome, String reagente, String material, String dose){
		super();
		this.nome = nome;
		this.reagente = reagente;
		this.material = material;
		this.dose = dose;
	}
	public Vacina() {
		
	}
}
package br.vacinas.entidade;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "equipamento")
public class Equipamento {
	
	@Id
	
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	
	private Long id;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	@Column(length = 50, nullable = false)
	private String nomeEquip;
	@Column(length = 50, nullable = false)
	private String codEquip;
	@Column(length = 50, nullable = false)
	private String tipoEquip;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "medico_id")
	private Medico medico;
	@Column(length = 50, nullable = false, unique = true)
	private String identificador;
	
	public Equipamento(Medico medico, String nomeEquip, String codEquip, String tipoEquip, String identificador) {
		super();
		this.nomeEquip = nomeEquip;
		this.codEquip = codEquip;
		this.tipoEquip = tipoEquip;
		this.identificador = identificador;
		this.medico = medico;
	}
	public Equipamento(String nomeEquip, String codEquip, String tipoEquip, String identificador) {
		super();
		this.nomeEquip = nomeEquip;
		this.codEquip= codEquip;
		this.tipoEquip=tipoEquip;
		this.identificador = identificador;
	}
	public Equipamento(Long id, int idMedico, String nomeEquip, String codEquip,String tipoEquip, String identificador) {
		super();
		this.nomeEquip = nomeEquip;
		this.codEquip = codEquip;
		this.tipoEquip=tipoEquip;
		this.identificador=identificador;
		this.medico=medico;
		this.setId(id);
	}
	public Equipamento() {
		
	}
	public String getNomeEquip() {
		return nomeEquip;
	}
	public void setNomeEquip(String nomeEquip) {
		this.nomeEquip = nomeEquip;
	}
	public String getCodEquip() {
		return codEquip;
	}
	public void setCodEquip(String codEquip) {
		this.codEquip = codEquip;
	}
	public String getTipoEquip() {
		return tipoEquip;
	}
	public void setTipoEquip(String tipoEquip) {
		this.tipoEquip = tipoEquip;
	}
	public Medico getMedico() {
		return medico;
	}
	public void setMedico(Medico medico) {
		this.medico = medico;
	}
	public String getIdentificador() {
		return identificador;
	}
	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

}

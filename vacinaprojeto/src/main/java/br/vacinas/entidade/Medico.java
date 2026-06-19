package br.vacinas.entidade;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name = "medico")
public class Medico{
	
	
	@Id
	 
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	
	
	
	private Long id; 
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(length = 45, nullable = false)
	private  String nome;
	@Column(length = 45, nullable = false)
	private String sexo;
	@Column(length = 50, nullable = false)
	protected String idade;
	@Column(length = 50, nullable = false)
	protected String cpf;
	@Column(length = 50, nullable = false)
	protected String crm;
	
	@OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Equipamento> equipamentos; 
	
	public Medico(String nome, String sexo, String idade, String cpf, String crm, List<Equipamento> equipamentos) {
		super();
		this.nome=nome;
		this.sexo = sexo;
		this.idade = idade;
		this.cpf = cpf;
		this.crm =crm;
	}
	
	public Medico() {
		
	}
	public List<Equipamento> getEquipamentos() {
		return equipamentos;
	}
	public void setEquipamentos(List<Equipamento> equipamentos) {
		this.equipamentos = equipamentos;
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
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getCrm() {
		return crm;
	}
	public void setCrm(String crm) {
		this.crm = crm;
	}
	
}
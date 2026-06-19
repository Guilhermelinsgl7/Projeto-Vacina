package br.vacinas.servico;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.EquipamentoException;
import br.vacinas.interfaces.repositorio.IEquipamentoRepositorio;
import br.vacinas.repositorio.EquipamentoRepositorio;

public class EquipamentoServico implements IEquipamentoRepositorio {
	
	private EquipamentoRepositorio equipamentoRepositorioMySQL;
	
	public EquipamentoServico() {
		this.equipamentoRepositorioMySQL = new EquipamentoRepositorio();
	}

	public void salvar(Equipamento equipamento) {
	String identificador=String.valueOf(new Random().nextInt());
	equipamento.setIdentificador(identificador);
	this.equipamentoRepositorioMySQL.salvar(equipamento);
	}

	public void editar(Equipamento equipamento) {
		this.equipamentoRepositorioMySQL.editar(equipamento);
		
	}

	
    public void excluir(Equipamento equipamento) {
		this.equipamentoRepositorioMySQL.excluir(equipamento);
		
	}

	
    public List<Equipamento> listar() {
		return this.equipamentoRepositorioMySQL.listar();
	}
    
    public Equipamento listarEquipamentoPorCodigo(long codigo) {
		return this.equipamentoRepositorioMySQL.buscar(codigo);
	}
    

	public ArrayList<Equipamento> consultarPorNome(String nome) throws EquipamentoException {
		return this.equipamentoRepositorioMySQL.consultarPorNome(nome);
	}

	@Override
	public Equipamento consultarPorIdentificador(String identificador) throws EquipamentoException {
		return this.equipamentoRepositorioMySQL.consultarPorIdentificador(identificador);
	}

	@Override
	public ArrayList<Equipamento> consultarPorIdMedico(long idMedico) throws EquipamentoException {
		return this.equipamentoRepositorioMySQL.consultarPorIdMedico(idMedico);
	}


	@Override
	public ArrayList<Equipamento> consultarPorCpfMedico(String cpfMedico) throws EquipamentoException {
		return this.equipamentoRepositorioMySQL.consultarPorCpfMedico(cpfMedico);
	}

}
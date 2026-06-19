package br.vacinas.interfaces.repositorio;

import java.util.ArrayList;
import java.util.List;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.EquipamentoException;

public interface IEquipamentoRepositorio {
	
	public void salvar(Equipamento equipamento);
	public void editar(Equipamento equipamento);
	public void excluir(Equipamento equipamento);
	public List<Equipamento> listar();
	public ArrayList<Equipamento> consultarPorNome(String nome) throws EquipamentoException;
	public Equipamento consultarPorIdentificador(String identificador) throws EquipamentoException;
	public ArrayList<Equipamento> consultarPorIdMedico(long idMedico) throws EquipamentoException;
	public ArrayList<Equipamento> consultarPorCpfMedico(String cpfMedico) throws EquipamentoException;
}

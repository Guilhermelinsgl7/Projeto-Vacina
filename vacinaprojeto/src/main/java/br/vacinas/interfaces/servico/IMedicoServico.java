package br.vacinas.interfaces.servico;

import java.util.ArrayList;
import java.util.List;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.MedicoException;

public interface IMedicoServico { 

	public void cadastrarMedico(String nome, String sexo, String idade, String cpf, String crm, List<Equipamento> equipamentos) throws MedicoException;
	public void alterarMedico(String nome, String sexo, String idade, String cpf, String crm, List<Equipamento> equipamentos);
	public void alterarMedico(Medico medico);
	public void removerMedico(String cpf, int codigo);
	public Medico listarMedicoPorCpf(String cpf);
	public ArrayList<Medico> listarMedicos();
	public Medico listarMedicoPorCodigo(long codigo );
		
}
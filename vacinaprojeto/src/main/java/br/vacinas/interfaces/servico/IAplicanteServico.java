package br.vacinas.interfaces.servico;

import java.util.ArrayList;

import br.vacinas.entidade.Aplicante;
import br.vacinas.exceptions.AplicanteException;

public interface IAplicanteServico {

	public void cadastrarAplicante(String nome, String sexo, String idade, String cpf, String crm) throws AplicanteException;
	public void alterarAplicante(String nome, String sexo, String idade, String cpf, String crm);
	public void alterarAplicante(Aplicante aplicante);
	public void removerAplicante(String cpf, int codigo);
	public Aplicante listarAplicantePorCpf(String cpf);
	public ArrayList<Aplicante> listarAplicantes();
	public Aplicante listarAplicantePorCodigo(long codigo);
	
	
}

package br.vacinas.interfaces.repositorio;

import java.util.ArrayList;
import br.vacinas.entidade.Medico;

public interface IMedicoRepositorio {
	
	
	public void salvar(Medico medico);
	public boolean alterar(Medico medico);
	public Medico consultarPorCpf(String cpf);
	public void remover(Medico medico);
	public ArrayList<Medico> listarTodos();
	public Medico buscar(long id);
	public ArrayList<Medico> consultarPorNome(String nome);

}

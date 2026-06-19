package br.vacinas.interfaces.repositorio;

import java.util.ArrayList;

import br.vacinas.entidade.Aplicante;

public interface IAplicanteRepositorio {
	
	public void salvar(Aplicante aplicante);
	public boolean alterar(Aplicante aplicante);
	public Aplicante consultarPorCpf(String cpf);
	public void remover(Aplicante aplicante);
	public ArrayList<Aplicante> listarTodos();
	public Aplicante buscar(long id);
	public ArrayList<Aplicante> consultarPorNome(String nome);


}

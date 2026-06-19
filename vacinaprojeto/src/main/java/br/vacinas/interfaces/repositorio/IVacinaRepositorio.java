package br.vacinas.interfaces.repositorio;

import java.util.ArrayList;

import br.vacinas.entidade.Vacina;

public interface IVacinaRepositorio {
	public Vacina consultarPorReagente(String reagente);
	public ArrayList<Vacina> listarTodos();
	public void salvar(Vacina vacina);
	public boolean alterar(Vacina Vacina);
	public void remover(Vacina Vacina);
	public Vacina buscar(long id);
	public ArrayList<Vacina> consultarPorNome(String nome);
}
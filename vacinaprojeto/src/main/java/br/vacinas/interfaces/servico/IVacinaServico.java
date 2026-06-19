package br.vacinas.interfaces.servico;

import java.util.ArrayList;
import java.util.List;

import br.vacinas.entidade.Vacina;
import br.vacinas.exceptions.VacinaException;

public interface IVacinaServico {
	public void cadastrarVacina(String nome, String reagente, String material, String dose) throws VacinaException;
	public void alterarVacina(String nome, String reagente, String material, String dose);
	public Vacina listarVacinaPorCodigo( long codigo );
	public Vacina listarVacinaPorReagente(String reagente);
	public void alterarVacina(Vacina vacina);
	public ArrayList<Vacina> listarVacina();
	public void removerVacina(String reagente, int codigo);	
}
package br.vacinas.interfaces.servico;

import java.util.List;
import java.util.ArrayList;
import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;

public interface IEquipamentoServico {
	public void cadastrar(Medico medico, String nomeEquip, String codEquip,String tipoEquip, String identificador);
	public void alterar(String nomeEquip, String codEquip,String tipoEquip, String identificador, List<Equipamento> equipamentos);
	public void remover(String cpf, int codigo);
	public ArrayList<Equipamento> listarTodos();

}
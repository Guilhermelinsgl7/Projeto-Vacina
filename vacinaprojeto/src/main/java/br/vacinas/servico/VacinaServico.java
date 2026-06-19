package br.vacinas.servico;

import java.util.ArrayList;
import java.util.List;

import br.vacinas.entidade.Vacina;
import br.vacinas.exceptions.VacinaException;
import br.vacinas.interfaces.servico.IVacinaServico;
import br.vacinas.repositorio.VacinaRepositorio;

public class VacinaServico implements IVacinaServico {
	
	private VacinaRepositorio vacinaRepositorioMySQL;
	
	public VacinaServico() {
		this.vacinaRepositorioMySQL = new VacinaRepositorio();
	}


	public void cadastrarVacina(String nome, String reagente, String material, String dose) throws VacinaException {
	try {	
		Vacina novaVacina = new Vacina(nome,reagente,material,dose);
		if(nome == "")
			throw new VacinaException("NOME NULO");
		if(reagente == "")
			throw new VacinaException("REAGENTE NULO");
		this.vacinaRepositorioMySQL.salvar(novaVacina);
		System.out.println("NOVA VACINA CASTRADA COM SUCESSO");
	  } catch(Exception e) {
		  System.out.println("FALHA AO CADASTRAR NOVA VACINA"+" Erro: "+e.getMessage());
	  }
	}

	
	public void alterarVacina(String nome, String reagente, String material, String dose) {
		try {
			boolean encontrado=false;	
			Vacina novaVacina = new Vacina(nome,reagente,material,dose);
			
			if(this.vacinaRepositorioMySQL.alterar(novaVacina))		 
				System.out.println("VACINA ALTERADA COM SUCESSO");
			else				
				System.out.println("VACINA NAO ENCONTRADA");
	} catch (Exception e) {
		System.out.println("ERROR - AO ALTERAR DADOS DA VACINA -"+e.getMessage());
	}
		
	}

	
	public void alterarVacina(Vacina vacina) {
		try {
			 if(vacina.getNome().length()<3) 
				 throw new VacinaException("Vacina esta incorreto");
				 if(this.vacinaRepositorioMySQL.alterar(vacina))
					 System.out.println("Vacina alterado com sucesso");
				 else
					 System.out.println("...........................");
			  }catch(Exception e) {
				 System.out.println("Falha ao alterar Vacina"+"Error: "+e.getMessage());
		 }
	}

	
	public void removerVacina(String reagente, int codigo) {
	try {	
		Vacina novaVacina = this.vacinaRepositorioMySQL.consultarPorReagente(reagente);
		if(novaVacina != null)
			this.vacinaRepositorioMySQL.remover(novaVacina);
		else
			System.out.println("Vacina invalido ou nao encontrado");
	}catch(Exception e) {
		 System.out.println("Falha ao remover"+"Error: "+e.getMessage());
  }
}

	
	public Vacina listarVacinaPorReagente(String reagente) {
		
		Vacina vacina=this.vacinaRepositorioMySQL.consultarPorReagente(reagente);
		
		if(vacina !=null)
			 System.out.println("Nome:"+vacina.getNome());
		return vacina;
	}

	
	public ArrayList<Vacina> listarVacinas() {
        ArrayList<Vacina> vacinas = new ArrayList<Vacina>(this.vacinaRepositorioMySQL.listarTodos());
		return vacinas;
	}


	
	
	public Vacina listarVacinaPorCodigo(long codigo) {
		return this.vacinaRepositorioMySQL.buscar(codigo);
	}



	public ArrayList<Vacina> listarVacina() {
		ArrayList<Vacina> vacinas = new ArrayList<Vacina>(this.vacinaRepositorioMySQL.listarTodos());
		return vacinas;
	}


	public void cadastrarAplicante(String nomeAplicante, String idAplicante) {
		// TODO Auto-generated method stub
		
	}

}

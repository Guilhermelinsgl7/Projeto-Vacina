package br.vacinas.servico;

import java.util.ArrayList;

import br.vacinas.entidade.Aplicante;
import br.vacinas.exceptions.AplicanteException;
import br.vacinas.interfaces.servico.IAplicanteServico;
import br.vacinas.repositorio.AplicanteRepositorio;

public class AplicanteServico implements IAplicanteServico {
	
    
	private AplicanteRepositorio aplicanteRepositorioMySQL;
	
	public AplicanteServico() {
		this.aplicanteRepositorioMySQL = new AplicanteRepositorio();
	}

	@Override
	public void cadastrarAplicante(String nome, String sexo, String idade, String cpf, String crm) throws AplicanteException {
	try {	
		Aplicante novoAplicante = new Aplicante(nome,sexo,idade,cpf,crm);
		if(nome == "")
			throw new AplicanteException("NOME NULO");
		if(cpf == "")
			throw new AplicanteException("CPF NULO");
		this.aplicanteRepositorioMySQL.salvar(novoAplicante);
		System.out.println("NOVO Aplicante CASTRADA COM SUCESSO");
	  } catch(Exception e) {
		  System.out.println("FALHA AO CADASTRAR NOVA Aplicante"+" Erro: "+e.getMessage());
	  }
	}

	@Override
	public void alterarAplicante(String nome, String sexo, String idade, String cpf, String crm) {
		try {
			boolean encontrado=false;	
			Aplicante novoAplicante = new Aplicante(nome,sexo,idade,cpf,crm);
			
			if(this.aplicanteRepositorioMySQL.alterar(novoAplicante))		 
				System.out.println("Aplicante ALTERADO COM SUCESSO");
			else				
				System.out.println("Aplicante NAO ENCONTRADO");
	} catch (Exception e) {
		System.out.println("ERROR - AO ALTERAR DADOS Do Aplicante -"+e.getMessage());
	}
		
	}

	@Override
	public void alterarAplicante(Aplicante aplicante) {
		try {
			 if(aplicante.getNome().length()<3) 
				 throw new AplicanteException("Aplicante esta incorreto");
				 if(this.aplicanteRepositorioMySQL.alterar(aplicante))
					 System.out.println("aplicante alterado com sucesso");
				 else
					 System.out.println("...........................");
			  }catch(Exception e) {
				 System.out.println("Falha ao alterar aplicante"+"Error: "+e.getMessage());
		 }
	}

	@Override
	public void removerAplicante(String cpf, int codigo) {
	try {	
		Aplicante novoAplicante = this.aplicanteRepositorioMySQL.consultarPorCpf(cpf);
		if(novoAplicante != null)
			this.aplicanteRepositorioMySQL.remover(novoAplicante);
		else
			System.out.println("Aplicante invalido ou nao encontrado");
	}catch(Exception e) {
		 System.out.println("Falha ao remover"+"Error: "+e.getMessage());
  }
}

	@Override
	public Aplicante listarAplicantePorCpf(String cpf) {
		
		Aplicante aplicante=this.aplicanteRepositorioMySQL.consultarPorCpf(cpf);
		
		if(aplicante !=null)
			 System.out.println("Nome:"+aplicante.getNome());
		return aplicante;
	}

	@Override
	public ArrayList<Aplicante> listarAplicantes() {
        ArrayList<Aplicante> aplicantes = new ArrayList<Aplicante>(this.aplicanteRepositorioMySQL.listarTodos());
		return aplicantes;
	}


	
	@Override
	public Aplicante listarAplicantePorCodigo(long codigo) {
		return this.aplicanteRepositorioMySQL.buscar(codigo);
	}


}

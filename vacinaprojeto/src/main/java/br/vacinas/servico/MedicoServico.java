package br.vacinas.servico;

import java.util.ArrayList;
import java.util.List;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.exceptions.MedicoException;
import br.vacinas.interfaces.servico.IMedicoServico;
import br.vacinas.repositorio.MedicoRepositorio;

public class MedicoServico implements IMedicoServico {
	private MedicoRepositorio medicoRepositorioMySQL;
	
	
	
	public MedicoServico() {
		this.medicoRepositorioMySQL = new MedicoRepositorio();
	}


	@Override
	public void cadastrarMedico(String nome, String sexo, String idade, String cpf, String crm, List<Equipamento> equipamentos) throws MedicoException {
		
	try {	
		Medico novoMedico = new Medico(nome,sexo,idade,cpf,crm,equipamentos);
		if(nome == "")
			throw new MedicoException("Nome nulo");
		if(sexo == "")
			throw new MedicoException("CNPJ nulo");
		if(idade == "")
			throw new MedicoException("idade nula");
		if(cpf == "")
			throw new MedicoException("cpf nulo");
		if(crm =="")
			throw new MedicoException("crm nulo");
		this.medicoRepositorioMySQL.salvar(novoMedico);
		System.out.println("Novo medico cadastrado com sucesso");
	  } catch(Exception e) {
		  System.out.println("Falha ao cadastrar novo medico"+" Erro: "+e.getMessage());
	  }
	}

	@Override
	public void alterarMedico(String nome, String sexo, String idade, String cpf, String crm, List<Equipamento> equipamentos) {
		try {
			boolean encontrado=false;	
			Medico novoMedico =new Medico(nome,sexo,idade,cpf,crm,equipamentos);
			if(this.medicoRepositorioMySQL.alterar(novoMedico))
				System.out.println("Medico ALTERADO COM SUCESSO");
			else				
				System.out.println("Medico NAO ENCONTRADO");
	} catch (Exception e) {
		System.out.println("ERROR - AO ALTERAR DADOS DO Medico -"+e.getMessage());
	}
		
	}

	@Override
	public void alterarMedico(Medico medico) { 
		try {
			 if(medico.getNome().length()<2) 
				 throw new MedicoException("Nome esta incorreto");
				 if(this.medicoRepositorioMySQL.alterar(medico))
					 System.out.println("Medico alterado com sucesso");
				 else
					 System.out.println("------------------");
			  }catch(Exception e) {
				 System.out.println("Falha ao alterar Medico"+"Error: "+e.getMessage());
		 }
	}

	@Override
	public void removerMedico(String cpf, int codigo) { 
	try {	
		Medico novoMedico = this.medicoRepositorioMySQL.consultarPorCpf(cpf);
		if(novoMedico != null)
			this.medicoRepositorioMySQL.remover(novoMedico);
		else
			System.out.println("Autor invalido ou nao encontrado");
	}catch(Exception e) {
		 System.out.println("Falha ao remover"+"Error: "+e.getMessage());
  }
}

	@Override
	public Medico listarMedicoPorCpf(String cpf) {
		Medico medico=this.medicoRepositorioMySQL.consultarPorCpf(cpf);
		if(medico !=null)
			 System.out.println("Nome:"+medico.getNome());
		return medico;
	}

	@Override
	public ArrayList<Medico> listarMedicos() {
     ArrayList<Medico> medicos = new ArrayList<Medico>(this.medicoRepositorioMySQL.listarTodos());
		return medicos;
	}


	
	@Override
	public Medico listarMedicoPorCodigo(long codigo) {
		return this.medicoRepositorioMySQL.buscar(codigo);
	}

}
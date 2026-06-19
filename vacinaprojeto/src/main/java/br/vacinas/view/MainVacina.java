	package br.vacinas.view;

import java.util.ArrayList;

import br.vacinas.entidade.Aplicante;
import br.vacinas.entidade.Equipamento;
import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Vacina;
import br.vacinas.repositorio.AplicanteRepositorio;
import br.vacinas.repositorio.MedicoRepositorio;
import br.vacinas.repositorio.VacinaRepositorio;

public class MainVacina {
	public static void main(String[]args) {
		
	/*Vacina vacinas = new Vacina("virus","imunologico","de tratamento","tardio");
	VacinaRepositorio vacina = new VacinaRepositorio();
	vacina.salvar(vacinas);
	System.out.println(vacinas);*/
	
	
	
	Aplicante aplicantes = new Aplicante("Carlos","Masculino","24","1245125412","412412");
	AplicanteRepositorio aplic = new AplicanteRepositorio();
	aplic.salvar(aplicantes);
	System.out.println(aplicantes);
	
	
	ArrayList<Equipamento> equip = new ArrayList<Equipamento>(); 
	
	Equipamento eq = new Equipamento("ane","age","ali","123");
	equip.add(eq);
		
	Medico medico = new Medico("Med.Paulo Afonso","masculino","50","124124123","12314", equip);
	
	MedicoRepositorio mr = new MedicoRepositorio();
	mr.salvar(medico);
	
	System.out.println(medico);
	}
	
	
	

	
	
    
}
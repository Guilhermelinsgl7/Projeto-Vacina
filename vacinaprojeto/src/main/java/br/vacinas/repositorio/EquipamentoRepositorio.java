package br.vacinas.repositorio;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;


import br.vacinas.entidade.Equipamento;
import br.vacinas.interfaces.repositorio.IEquipamentoRepositorio;
import br.vacinas.exceptions.EquipamentoException;

public class EquipamentoRepositorio extends GenericRepository<Equipamento> implements IEquipamentoRepositorio {

	@Override
	public ArrayList<Equipamento> consultarPorNome(String nome) throws EquipamentoException {
		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			
			CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			CriteriaQuery<Equipamento> criteria = builder.createQuery(Equipamento.class);
			Root<Equipamento> equipamentoRoot = criteria.from(Equipamento.class);
			criteria.select(equipamentoRoot);

			
			criteria.where(builder.equal(equipamentoRoot.get("nome"), nome));
			ArrayList<Equipamento> equipamentos = (ArrayList<Equipamento>) ((EntityManager) entityManagerFactory).createQuery(criteria).getResultList();			 
			return equipamentos;

		} catch (RuntimeException e) {
			System.out.println("EquipamentoRepositorio.consultarPorNome" + e.toString());
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	@Override
	public Equipamento consultarPorIdentificador(String identificador) throws EquipamentoException {
		 
		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			
			CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			CriteriaQuery<Equipamento> criteria = builder.createQuery(Equipamento.class);
			Root<Equipamento> equipamentoRoot = criteria.from(Equipamento.class);
			criteria.select(equipamentoRoot);

			
			criteria.where(builder.equal(equipamentoRoot.get("identificador"), identificador));
			Equipamento equipamento = ((EntityManager) entityManagerFactory).createQuery(criteria).getSingleResult();			 
			return equipamento;

		} catch (RuntimeException e) {
			System.out.println("EquipamentoRepositorio.consultarPorIdentificador" + e.toString());
			
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}


	
	@Override
	public ArrayList<Equipamento> consultarPorIdMedico(long idMedico) throws EquipamentoException {
		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			// **creating CriteriaBuilder**
			 
			 CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			 CriteriaQuery<Equipamento> criteria = builder.createQuery(Equipamento.class);
			 ArrayList<Equipamento> equipamentos=null;
			 
			equipamentos = (ArrayList<Equipamento>) entityManager.createQuery("FROM br.vacinas.entidade.Equipamento c WHERE c.medico.id = :idMedico")
		            .setParameter("idMedico", idMedico).getResultList();
		            
		            
				 
			return equipamentos;   
			
		 
		} catch (RuntimeException e) {
			System.out.println("EquipamentoRepositorio.consultarPorIdMedico" + e.toString());
			
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	
	@Override
	public ArrayList<Equipamento> consultarPorCpfMedico(String cpfMedico) throws EquipamentoException {
		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			 CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			 CriteriaQuery<Equipamento> criteria = builder.createQuery(Equipamento.class);
			 ArrayList<Equipamento> equipamentos=null;
			 
			equipamentos = (ArrayList<Equipamento>) entityManager.createQuery(" FROM br.vacinas.entidade.Equipamento c WHERE c.medico.cpfMedico = :cpfMedico")
            .setParameter("cpfMedico", cpfMedico).getResultList();
		            
		            
				 
			return equipamentos;   			 
 

		} catch (RuntimeException e) {
			System.out.println("EquipamentoRepositorio.consultarPorCpfMedico" + e.toString());
			
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	
	
}
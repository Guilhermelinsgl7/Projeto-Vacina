package br.vacinas.repositorio;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import br.vacinas.entidade.Medico;
import br.vacinas.entidade.Equipamento;
import br.vacinas.interfaces.repositorio.IMedicoRepositorio;

public class MedicoRepositorio extends GenericRepository<Medico> implements IMedicoRepositorio {
	@Override																	
	public void salvar(Medico medico) {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
				entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
				entityManager = entityManagerFactory.createEntityManager();				  
				transacao = entityManager.getTransaction(); 
				transacao.begin();
				 
				entityManager.persist(medico); 
				System.out.println("medico ID=" + medico.getId());
				System.out.println("PASSANDO NO salvar -INICIO");	
					
				transacao.commit();				
					
				System.out.println("PASSANDO NO salvar-FIN");
				
			} catch (RuntimeException e) {
				System.out.println("GenericRepository.salvar"+e.toString());
				throw e;
			} finally { 
			 if(entityManager!=null) {
				entityManager.close();
				entityManagerFactory.close();
				}
			}
		}
	
	@Override
	public boolean alterar(Medico medico) {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			  entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			  entityManager = entityManagerFactory.createEntityManager();
			  
			transacao = entityManager.getTransaction();
			transacao.begin();
			entityManager.merge(medico);
			System.out.println("medico ID=" + medico.getId());
			System.out.println("PASSANDO NO salvar EDITAR Medico");
			 
			transacao.commit();				
			
			System.out.println("PASSANDO NO salvar EDITAR Medico salvar-FIN");
			 
		} catch (RuntimeException e) {
			System.out.println("GenericRepository.salvar"+e.toString());
			throw e;
		} finally {
		 if(entityManager!=null) {
			entityManager.close();
			entityManagerFactory.close();
			}
		}
	return false;
}
	
	@Override
	public void remover(Medico medico) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public ArrayList<Medico> listarTodos() {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			  entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			  entityManager = entityManagerFactory.createEntityManager();
			  
			    CriteriaBuilder cb = entityManager.getCriteriaBuilder(); 
		        CriteriaQuery<Medico> cq = cb.createQuery(Medico.class);
		        Root<Medico> rootEntry = cq.from(Medico.class); 
		        CriteriaQuery<Medico> all = cq.select(rootEntry);
		        TypedQuery<Medico> allQuery = entityManager.createQuery(all);
		        System.out.println("--------------");
		        return new ArrayList<Medico>( allQuery.getResultList()); 
			 
		} catch (RuntimeException e) {
			System.out.println("GenericRepository.salvar"+e.toString());
			throw e;
		} finally {
		 if(entityManager!=null) {
			entityManager.close();
			entityManagerFactory.close();
			}
		}
	}
	
	@Override
	public Medico consultarPorCpf(String cpf) {

		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			 CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			 CriteriaQuery<Medico> criteria = builder.createQuery(Medico.class);
			 Medico medico= (Medico) entityManager.createQuery("FROM br.vacinas.entidade.Medico c WHERE c.cpf = :cpf") 
					 .setParameter("cpf", cpf).getSingleResult();	
			return medico;   
			
		} catch (RuntimeException e) {
			System.out.println("MedicoRepositorio.consultarPorCpf" + e.toString());
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	@Override
	public ArrayList<Medico> consultarPorNome(String nome) { 
		
		return null;
	}
}
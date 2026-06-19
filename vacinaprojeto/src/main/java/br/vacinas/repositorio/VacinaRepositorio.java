package br.vacinas.repositorio;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import br.vacinas.entidade.Vacina;
import br.vacinas.interfaces.repositorio.IVacinaRepositorio;

public class VacinaRepositorio extends GenericRepository<Vacina> implements IVacinaRepositorio {
																								
	 @Override
	 public void salvar(Vacina vacina) {
		 EntityTransaction transacao = null; 
		 EntityManagerFactory entityManagerFactory = null; // the same
		 EntityManager entityManager=null;
			try {
					entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia"); 
					entityManager = entityManagerFactory.createEntityManager();				  
					transacao = entityManager.getTransaction(); 
					transacao.begin(); 
					entityManager.persist(vacina);
					System.out.println("vacina ID=" + vacina.getId());
					System.out.println("PASSANDO NO salvar -INICIO");	
						
					transacao.commit();				
						
					System.out.println("PASSANDO NO salvar-FIM");
					
				} catch (RuntimeException e) { 
					System.out.println("GenericRepository.salvar"+e.toString()); 
				} finally { 
				 if(entityManager!=null) {
					entityManager.close();
					entityManagerFactory.close();
					}
				}
			}
	 
	
	 public boolean alterar(Vacina vacina) {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			  entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			  entityManager = entityManagerFactory.createEntityManager();
			  
			transacao = entityManager.getTransaction();
			transacao.begin();
			entityManager.merge(vacina);
			System.out.println("Vacina ID=" + vacina.getId());
			System.out.println("PASSANDO NO salvar EDITAR VACINA");
			 
			transacao.commit();				
			
			System.out.println("PASSANDO NO salvar EDITAR VACINA salvar-FIM");
			 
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
	
	public void remover(Vacina vacina) {
		
		
	}
	 
	 public ArrayList<Vacina> listarTodos() {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			CriteriaBuilder cb = entityManager.getCriteriaBuilder(); 
		        CriteriaQuery<Vacina> cq = cb.createQuery(Vacina.class); 
		        Root<Vacina> rootEntry = cq.from(Vacina.class); 
		        CriteriaQuery<Vacina> all = cq.select(rootEntry); 
		        TypedQuery<Vacina> allQuery = entityManager.createQuery(all); 
		        System.out.println("--------------");
		        return new ArrayList<Vacina>( allQuery.getResultList()); 
			 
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
	
	public Vacina consultarPorReagente(String reagente) {

		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			 CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			 CriteriaQuery<Vacina> criteria = builder.createQuery(Vacina.class);
			 Vacina vacina= (Vacina) entityManager.createQuery("FROM br.vacinas.entidade.Vacina c WHERE c.reagente = :reagente")
					 .setParameter("reagente", reagente).getSingleResult();		
			return vacina;   
			
		} catch (RuntimeException e) {
			System.out.println("VacinaRepositorio.consultarPorReagente" + e.toString());
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	//@Override
	public ArrayList<Vacina> consultarPorNome(String nome) {
		// TODO Auto-generated method stub
		return null;
	}
}
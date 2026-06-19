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

import br.vacinas.interfaces.repositorio.IAplicanteRepositorio;
import br.vacinas.entidade.Aplicante;

public class AplicanteRepositorio extends GenericRepository<Aplicante> implements IAplicanteRepositorio {

	 @Override
	 public void salvar(Aplicante aplicante) {
		 EntityTransaction transacao = null;
		 EntityManagerFactory entityManagerFactory = null;
		 EntityManager entityManager=null;
			try {
					entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
					entityManager = entityManagerFactory.createEntityManager();				  
					transacao = entityManager.getTransaction();
					transacao.begin(); 
					entityManager.persist(aplicante);
					System.out.println("Aplicante ID=" + aplicante.getId());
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
	 
	
	 public boolean alterar(Aplicante aplicante) {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			  entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			  entityManager = entityManagerFactory.createEntityManager();
			  
			transacao = entityManager.getTransaction();
			transacao.begin();
			entityManager.merge(aplicante);
			System.out.println("Aplicante ID=" + aplicante.getId());
			System.out.println("PASSANDO NO salvar EDITAR Aplicante");
			 
			transacao.commit();				
			
			System.out.println("PASSANDO NO salvar EDITAR Aplicante salvar-FIN");
			 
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
	
	public void remover(Aplicante aplicante) {
		
		
	}
	 
	 public ArrayList<Aplicante> listarTodos() {
	 EntityTransaction transacao = null;
	 EntityManagerFactory entityManagerFactory = null;
	 EntityManager entityManager=null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		        CriteriaQuery<Aplicante> cq = cb.createQuery(Aplicante.class);
		        Root<Aplicante> rootEntry = cq.from(Aplicante.class);
		        CriteriaQuery<Aplicante> all = cq.select(rootEntry);
		        TypedQuery<Aplicante> allQuery = entityManager.createQuery(all);
		        System.out.println("--------------");
		        return new ArrayList<Aplicante>( allQuery.getResultList());
			 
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
	
	public Aplicante consultarPorCpf(String cpf) {

		EntityManagerFactory entityManagerFactory = null;
		EntityManager entityManager = null;
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("vacinapersistencia");
			entityManager = entityManagerFactory.createEntityManager();
			
			 CriteriaBuilder builder = entityManagerFactory.getCriteriaBuilder();
			 CriteriaQuery<Aplicante> criteria = builder.createQuery(Aplicante.class);
			 Aplicante aplicante= (Aplicante) entityManager.createQuery("FROM br.vacinas.entidade.Aplicante c WHERE c.cpf = :cpf")
					 .setParameter("cpf", cpf).getSingleResult();				 
			return aplicante;   
			
		} catch (RuntimeException e) {
			System.out.println("VacinaRepositorio.consultarPorReagente" + e.toString());
			throw e;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}

	@Override
	public ArrayList<Aplicante> consultarPorNome(String nome) {
		// TODO Auto-generated method stub
		return null;
	}
	
}

package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.Borrow;
import librarymanagement.util.HibernateUtil;


public class BorrowDAOImpl implements BorrowDAO {

	
	
	@Override
	public void create(Borrow borrows) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.persist(borrows);
			em.getTransaction().commit();
			
		}finally {
			
			em.close();
		}
		
		
		
	}

	@Override
	public Borrow findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		try {
			
			return em.find(Borrow.class, id);
			
		}finally {
			
			em.close();
		}
		
	}

	@Override
	public List<Borrow> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select br from Borrow br", Borrow.class).getResultList();
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public void update(Borrow borrows) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(borrows);
			em.getTransaction().commit();
			
		}finally {
			
			em.close();
		}
		
		
		
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			
			Borrow borrows = em.find(Borrow.class, id);
			
			if(borrows != null) {
				
				em.remove(borrows);
				
			}
			
			em.getTransaction().commit();	
			
		}finally {
			
			em.close();
		}
		
		
		
	}

}

package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.BookCopy;
import librarymanagement.util.HibernateUtil;

public class BookCopyDAOImpl implements BookCopyDAO {
	
	@Override
	public void create(BookCopy bookCopy) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.persist(bookCopy);
			em.getTransaction().commit();	
			
		} catch(Exception e) {
			
			if(em.getTransaction().isActive()) {
				
				em.getTransaction().rollback();
				
			}
			throw e;
			
		} finally {
			em.close();
		}
		
		
		
	}

	@Override
	public BookCopy findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.find(BookCopy.class, id);
			
		}finally {
			em.close();
		}
		
		
	}

	@Override
	public List<BookCopy> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select bc from BookCopy bc", BookCopy.class).getResultList();
			
		}finally{
			
			em.close();
		}
		
		
	}

	@Override
	public void update(BookCopy bookCopy) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(bookCopy);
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
			BookCopy bookCopy = em.find(BookCopy.class, id);
			if(bookCopy != null) {
				em.remove(bookCopy);
			}
			em.getTransaction().commit();
			
		}finally {
			em.close();
			
		}
		
		
	}

}

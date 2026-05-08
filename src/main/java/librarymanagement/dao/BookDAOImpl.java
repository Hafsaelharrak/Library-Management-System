package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.Book;
import librarymanagement.util.HibernateUtil;

public class BookDAOImpl implements BookDAO {
	

	@Override
	public void create(Book book) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.persist(book);
			em.getTransaction().commit();
			
		}finally {
			em.close();
		}
		
		
	}

	@Override
	public Book findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		try {
			
			return em.find(Book.class, id);
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public List<Book> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select b from Book b", Book.class).getResultList();
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public void update(Book book) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(book);
			em.getTransaction().commit();
			
		}finally {
			
			em.close();
			
		}
		
		
		
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try{
			
			em.getTransaction().begin();
			Book book = em.find(Book.class, id); 
			if (book != null) {
				em.remove(book);
				
			} 
				em.getTransaction().commit();
				
			}finally {
				
				em.close();
				
			}
	
	}

}

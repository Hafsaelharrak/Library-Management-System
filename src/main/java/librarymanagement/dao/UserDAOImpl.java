package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.User;
import librarymanagement.util.HibernateUtil;

public class UserDAOImpl implements UserDAO {

	
	
	@Override
	public void create(User user) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.persist(user);
			em.getTransaction().commit();
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public User findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.find(User.class, id);
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select u from User u", User.class).getResultList();
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(user);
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
			
			User user = em.find(User.class, id);
			
			if(user != null) {
				em.remove(user);
			}
			
			em.getTransaction().commit();
			
		}finally{
			
			em.close();
		}
		
		
	}

}

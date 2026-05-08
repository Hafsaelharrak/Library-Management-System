package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.BorrowFee;
import librarymanagement.util.HibernateUtil;

public class BorrowFeeDAOImpl implements BorrowFeeDAO {

	@Override
	public void create(BorrowFee borrowFees) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.persist(borrowFees);
			em.getTransaction().commit();
			
		}finally {
			
			em.close();
		}
		
		
	}

	@Override
	public BorrowFee findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return  em.find(BorrowFee.class, id);
			
		}finally {
					
				em.close();
		}
		
		
	}

	@Override
	public List<BorrowFee> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select brf from BorrowFee brf", BorrowFee.class).getResultList();
			
		}finally {
					
				em.close();
		}
		
		
	}

	@Override
	public void update(BorrowFee borrowFees) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(borrowFees);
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
			
			BorrowFee borrowFees = em.find(BorrowFee.class, id);
			
			if(borrowFees != null) {
				
				em.remove(borrowFees);
				
			}
			
			em.getTransaction().commit();

			
		}finally {
					
				em.close();
		}
		
				
	}

}

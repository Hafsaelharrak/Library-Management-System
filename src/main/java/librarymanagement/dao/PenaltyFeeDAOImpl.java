package librarymanagement.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import librarymanagement.models.PenaltyFee;
import librarymanagement.util.HibernateUtil;

public class PenaltyFeeDAOImpl implements PenaltyFeeDAO {

	
	@Override
	public void create(PenaltyFee penaltyFees) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		try {
			
			em.getTransaction().begin();
			em.persist(penaltyFees);
			em.getTransaction().commit();
			
		}finally {
			em.close();
		}
		
		
		
	}

	@Override
	public PenaltyFee findById(Long id) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.find(PenaltyFee.class, id);
			
		}finally {
			em.close();
		}
		
		
	}

	@Override
	public List<PenaltyFee> findAll() {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			return em.createQuery("select pnf from PenaltyFee pnf", PenaltyFee.class).getResultList();
			
		}finally {
			em.close();
		}
		
		
	}

	@Override
	public void update(PenaltyFee penaltyFees) {
		// TODO Auto-generated method stub
		
		EntityManager em = HibernateUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			em.merge(penaltyFees);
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
			
			PenaltyFee penaltyFees = em.find(PenaltyFee.class, id);
			
			if(penaltyFees != null) {
				
				em.remove(penaltyFees);
				
			}
			
			em.getTransaction().commit();
			
		}finally {
			em.close();
		}
		
		
	}

}

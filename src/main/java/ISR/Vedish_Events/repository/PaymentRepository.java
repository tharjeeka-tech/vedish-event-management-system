package ISR.Vedish_Events.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.Vedish_Events.dto.PaymentUpdateDto;
import ISR.Vedish_Events.model.PaymentModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class PaymentRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertInsert( String invoice_id, BigDecimal paid_amount,
			String payment_method, String status, String date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_insert")
				.registerStoredProcedureParameter("invoice_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("paid_amount", BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("payment_method", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("invoice_id", invoice_id);
		query.setParameter("paid_amount",paid_amount);
		query.setParameter("payment_method", payment_method);
		query.setParameter("status", status);
		query.setParameter("date", date);
				
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Payment could not be created successfully" , e);
			}	
	}
	
	public String updatePayment(PaymentUpdateDto paymentUpdateDto) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_update")
				.registerStoredProcedureParameter("payment_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("invoice_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("paid_amount", BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("payment_method", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("payment_id", paymentUpdateDto.getPayment_id());
		query.setParameter("invoice_id", paymentUpdateDto.getInvoice_id());
		query.setParameter("paid_amount", paymentUpdateDto.getPaid_amount());
		query.setParameter("payment_method", paymentUpdateDto.getPayment_method());
		query.setParameter("status", paymentUpdateDto.getStatus());
		query.setParameter("date", paymentUpdateDto.getDate());
				
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Failed to update Payment details." , e);
			}			
	}
	
	@SuppressWarnings("unchecked")
	public List<PaymentModel> getidPayment(String payment_id){

	    StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_getId", PaymentModel.class)
	            .registerStoredProcedureParameter("payment_id", String.class, ParameterMode.IN)
	            .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);

	    query.setParameter("payment_id", payment_id);
	    List<PaymentModel> list = query.getResultList();
	    String result = (String) query.getOutputParameterValue("result");
	    System.out.println(result);
	    return list;	
	}
	
	public String deletePayment(String payment_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_delete")
				.registerStoredProcedureParameter("payment_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("payment_id", payment_id);
		try {
			query.execute();
	          return (String) query.getOutputParameterValue("result");
		}catch(Exception e) {
			throw new RuntimeException("Failed to delete payment details." , e);
		}
	}

	@SuppressWarnings("unchecked")
	public List<PaymentModel> getAllPayment(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_all", PaymentModel.class);
				query.execute();
		
		return query.getResultList();
		
	}
}

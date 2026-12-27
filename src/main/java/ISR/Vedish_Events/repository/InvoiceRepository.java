package ISR.Vedish_Events.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Repository;

import ISR.Vedish_Events.dto.InvoiceUpdateDto;
import ISR.Vedish_Events.model.InvoiceModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class InvoiceRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertInvoice(String booking_id, BigDecimal basic_amount, String invoice_date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_insert")
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("basic_amount", BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("invoice_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("booking_id", booking_id);
		query.setParameter("basic_amount", basic_amount);
		query.setParameter("invoice_date", invoice_date);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Invoice could not be created successfully" , e);
			}	
	}

	public String updateInvoice(InvoiceUpdateDto invoiceUpdateDto) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_update")
				.registerStoredProcedureParameter("invoice_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("basic_amount", BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("invoice_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("invoice_id", invoiceUpdateDto.getInvoice_id());
		query.setParameter("booking_id", invoiceUpdateDto.getBooking_id());
		query.setParameter("basic_amount", invoiceUpdateDto.getBasic_amount());
		query.setParameter("invoice_date", invoiceUpdateDto.getInvoice_date());		

		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Failed to update Invoice details." , e);
			}		
	}
	
	@SuppressWarnings("unchecked")
	public List<InvoiceModel> getInvoice(String invoice_id){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_getId", InvoiceModel.class)
				.registerStoredProcedureParameter("invoice_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		query.setParameter("invoice_id", invoice_id);
		
		List<InvoiceModel> list = query.getResultList();
		String result =(String) query.getOutputParameterValue("result");
	    System.out.println(result); 
		return list;
	}
	
	public String deleteInvoice(String invoice_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_delete")
				.registerStoredProcedureParameter("invoice_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		query.setParameter("invoice_id",invoice_id);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Failed to delete Your booking." , e);
			}	
	}
	
	
	@SuppressWarnings("unchecked")
	public List<InvoiceModel> getAllInvoice(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_all", InvoiceModel.class);
		
		query.execute();
		return query.getResultList();
	}

	
	public InvoiceModel getInvoiceById(String invoice_id) {

	    String query = "FROM InvoiceModel i WHERE i.invoice_id = :invoice_id";

	    List<InvoiceModel> list = entityManager
	            .createQuery(query, InvoiceModel.class)
	            .setParameter("invoice_id", invoice_id)
	            .getResultList();

	    return list.isEmpty() ? null : list.get(0);
	}
}

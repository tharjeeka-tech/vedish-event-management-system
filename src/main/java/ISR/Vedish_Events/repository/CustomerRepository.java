package ISR.Vedish_Events.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import ISR.Vedish_Events.dto.CustomerUpdateDto;

import ISR.Vedish_Events.model.CustomerModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class CustomerRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertCustomer( String full_name,String phone, String email, String address,
			String password, String register_date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_insert")
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("register_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("full_name", full_name);
		query.setParameter("phone", phone);
		query.setParameter("email", email);
		query.setParameter("address", address);
		query.setParameter("password", password);
		query.setParameter("register_date", register_date);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Customer account could not be created successfully" , e);
			}		
	}
	
	public String updateCustomer(CustomerUpdateDto  customerUpdateDto ) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_update")
				.registerStoredProcedureParameter("customer_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("register_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("customer_id", customerUpdateDto.getCustomer_id());
		query.setParameter("full_name", customerUpdateDto.getFull_name());
		query.setParameter("phone", customerUpdateDto.getPhone());
		query.setParameter("email", customerUpdateDto.getEmail());
		query.setParameter("address", customerUpdateDto.getAddress());
		query.setParameter("password", customerUpdateDto.getPassword());
		query.setParameter("register_date", customerUpdateDto.getRegister_date());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Failed to update Customer details." , e);
			}	
		
	}
	
	public Map<String , String> loginCustomer(String email,String password ){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_login")
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.OUT);
		query.setParameter("email", email);
		query.setParameter("password", password);
		
		Map<String, String> result = new HashMap<>();
		result.put("result", (String) query.getOutputParameterValue("result"));
		result.put("full_name", (String) query.getOutputParameterValue("full_name"));
		 return result;
	}
	
	@SuppressWarnings("unchecked")	
	public List<CustomerModel> getidCustomer(String customer_id){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_getId", CustomerModel.class)
				.registerStoredProcedureParameter("customer_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
		        .setParameter("customer_id", customer_id);
		
		List<CustomerModel> list = query.getResultList();
		String result =(String) query.getOutputParameterValue("result");
		 System.out.println(result); 
		return list;
				
	}
	
	public String deleteCustomer(String customer_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_delete")
				.registerStoredProcedureParameter("customer_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		query.setParameter("customer_id", customer_id);
		
		try {
			query.execute();
	          return (String) query.getOutputParameterValue("result");
		}catch(Exception e) {
			throw new RuntimeException("Failed to delete Your Account." , e);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public List<CustomerModel> getAllCustomer(){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_all", CustomerModel.class);
		
		query.execute();
		return query.getResultList();
	}

}

package ISR.Vedish_Events.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;
import ISR.Vedish_Events.dto.EmployeeUpdateDto;
import ISR.Vedish_Events.model.EmployeeModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class EmployeeRepository {
	
	@PersistenceContext
	private EntityManager entityManager;

	public String insertEmployee(String full_name, String phone, String email,
			String address, String password, String role, String join_date) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_emp_insert")
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("role", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("join_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("full_name", full_name);
		query.setParameter("phone", phone);
		query.setParameter("email", email);
		query.setParameter("address", address);
		query.setParameter("password", password);
		query.setParameter("role", role);
		query.setParameter("join_date", join_date);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Employee register could not be created successfully" , e);
			}		
	}
	
	public String updateEmployee( EmployeeUpdateDto employeeUpdateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_emp_update")
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("address", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("role", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("join_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("emp_id", employeeUpdateDto.getEmp_id());
		query.setParameter("full_name", employeeUpdateDto.getFull_name());
		query.setParameter("phone", employeeUpdateDto.getPhone());
		query.setParameter("email", employeeUpdateDto.getEmail());
		query.setParameter("address", employeeUpdateDto.getAddress());
		query.setParameter("password", employeeUpdateDto.getPassword());
		query.setParameter("role", employeeUpdateDto.getRole());
		query.setParameter("join_date", employeeUpdateDto.getJoin_date());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Failed to update Employee details." , e);
			}	
	}
	
	public Map<String, String> loginEmployee(String email,String password ){		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_emp_login")
				.registerStoredProcedureParameter("email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("full_name", String.class, ParameterMode.OUT)
		        .registerStoredProcedureParameter("role", String.class, ParameterMode.OUT);
		
		query.setParameter("email", email);
		query.setParameter("password", password);		
		query.execute();
		
		Map<String, String> result =new HashMap<>();
		result.put("result", (String)query.getOutputParameterValue("result"));
		result.put("full_name", (String) query.getOutputParameterValue("full_name"));
		result.put("role", (String) query.getOutputParameterValue("role"));
		return result;
	}
	
	@SuppressWarnings("unchecked")
	public List<EmployeeModel> getidEmployee(String emp_id){
		StoredProcedureQuery query =entityManager.createStoredProcedureQuery("sp_emp_getId", EmployeeModel.class)
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		        query.setParameter("emp_id", emp_id);
		        query.execute();
		
		        List<EmployeeModel> list = query.getResultList();
		        String result = (String) query.getOutputParameterValue("result");
		        System.out.println(result);
		        return list;
	}
	
	public String deleteEmployee(String emp_id) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_emp_delete")
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		query.setParameter("emp_id", emp_id);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Failed to delete Employee details." , e);
			}			
	}
	
	public List<EmployeeModel> getEmployeesByRole(String role) {

	    return entityManager.createQuery(
	            "FROM EmployeeModel WHERE LOWER(role) = LOWER(:role)",
	            EmployeeModel.class)
	            .setParameter("role", role)
	            .getResultList();
	}
}

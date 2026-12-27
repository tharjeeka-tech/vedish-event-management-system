package ISR.Vedish_Events.repository;

import java.util.List;

import org.springframework.stereotype.Repository;


import ISR.Vedish_Events.dto.ServiceInsertDto;
import ISR.Vedish_Events.model.ServiceModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class ServiceRepository {
	
	@PersistenceContext
	private EntityManager  entityManager;
	
	public String insertService(String service_id, String service_type, String package_price, String status,
			String description) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_insert")
				.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("service_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("package_price", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("service_id", service_id );
		query.setParameter("service_type", service_type);
		query.setParameter("package_price", package_price);
		query.setParameter("status", status);
		query.setParameter("description", description);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Service could not be added successfully" , e);
			}	
	}
	
	public String updateService(ServiceInsertDto serviceInsertDto) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_update")
				.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("service_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("package_price", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("service_id", serviceInsertDto.getService_id());
		query.setParameter("service_type", serviceInsertDto.getService_type());
		query.setParameter("package_price", serviceInsertDto.getPackage_price());
		query.setParameter("status", serviceInsertDto.getStatus());
		query.setParameter("description", serviceInsertDto.getDescription());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Failed to update Service details."  , e);
			}	
	}		
	

	@SuppressWarnings("unchecked")
	public List<ServiceModel> serviceGetId(String service_id){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_getId", ServiceModel.class)
				.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
			     .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT) 
				.setParameter("service_id", service_id);

	   List<ServiceModel> list = query.getResultList();
		    String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	
	public String serviceDelete(String service_id) {
    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_delete")
    			.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
    	
    	query.setParameter("service_id", service_id);
    	try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Service Deleted Failed" , e);
			}
    }
	
	

	 @SuppressWarnings("unchecked")
		public List<ServiceModel> getAllServices(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_all", ServiceModel.class);
			
			query.execute();
			return query.getResultList();
		}

}

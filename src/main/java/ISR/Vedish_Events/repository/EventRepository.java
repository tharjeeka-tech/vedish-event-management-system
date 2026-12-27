package ISR.Vedish_Events.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import ISR.Vedish_Events.dto.EventUpdateDto;
import ISR.Vedish_Events.model.EventModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class EventRepository {
	
	@PersistenceContext
	private EntityManager  entityManager;
	
	public String eventInsert(String booking_id,  String event_incharge, String staffs, String event_date,
			String description) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_event_arrangement_insert")
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_incharge", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("staffs", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("booking_id", booking_id);
		query.setParameter("event_incharge", event_incharge);
		query.setParameter("staffs", staffs);
		query.setParameter("event_date", event_date);
		query.setParameter("description", description);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Event could not be added successfully" , e);
			}	
	}

	
	public String eventUpdate(EventUpdateDto eventUpdateDto) {
		
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_event_arrangement_update")
				.registerStoredProcedureParameter("arrangement_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_incharge", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("staffs", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("description", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("arrangement_id", eventUpdateDto.getArrangement_id());
		query.setParameter("booking_id", eventUpdateDto.getBooking_id());
		query.setParameter("event_incharge", eventUpdateDto.getEvent_incharge());
		query.setParameter("staffs", eventUpdateDto.getStaffs());
		query.setParameter("event_date", eventUpdateDto.getEvent_date());
		query.setParameter("description",eventUpdateDto.getDescription());
		
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Failed to update new event Descoration details."  , e);
			}	
	}
	
	@SuppressWarnings("unchecked")
	public List<EventModel> eventGetid(String arrangement_id){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_event_arrangement_getId" , EventModel.class)
                                          .registerStoredProcedureParameter("arrangement_id", String.class, ParameterMode.IN)
                                          .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
                                query.setParameter("arrangement_id", arrangement_id);        

		List<EventModel> list = query.getResultList();
		String result =(String) query.getOutputParameterValue("result");
		System.out.print(result);
		return list;
	}
	
	public String eventDelete(String arrangement_id) {
    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_event_arrangement_delete")
    			.registerStoredProcedureParameter("arrangement_id", String.class, ParameterMode.IN)
    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
    	
    	query.setParameter("arrangement_id", arrangement_id);
    	try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Event Deleted Failed" , e);
			}
    }
	

	 @SuppressWarnings("unchecked")
		public List<EventModel> getAllEvent(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_event_arrangement_all", EventModel.class);
			
			query.execute();
			return query.getResultList();
		}
	
}

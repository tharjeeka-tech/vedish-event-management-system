package ISR.Vedish_Events.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import ISR.Vedish_Events.dto.BookingUpdateDto;
import ISR.Vedish_Events.model.BookingModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookingRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertBooking( String customer_id, String service_id, String decoration_type,
			String theme_type, String venue, String area, String booking_date, String guests_count,
			String event_date, String event_time, String music, String remark) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_insert")
				.registerStoredProcedureParameter("customer_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("decoration_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("theme_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("venue", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("area", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("booking_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("guests_count", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_time", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("music", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("remark", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("customer_id", customer_id);
		query.setParameter("service_id", service_id);
		query.setParameter("decoration_type", decoration_type);
		query.setParameter("theme_type", theme_type);
		query.setParameter("venue", venue);
		query.setParameter("area", area);
		query.setParameter("booking_date", booking_date);
		query.setParameter("guests_count", guests_count);
		query.setParameter("event_date", event_date);
		query.setParameter("event_time", event_time);
		query.setParameter("music", music);
		query.setParameter("remark", remark);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Booking could not be created successfully" , e);
			}			
	}
	
	public String updateBooking(BookingUpdateDto bookingUpdateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_update")
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("customer_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("service_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("decoration_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("theme_type", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("venue", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("area", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("booking_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("guests_count", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("event_time", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("music", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("remark", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("booking_id", bookingUpdateDto.getBooking_id());
		query.setParameter("customer_id", bookingUpdateDto.getCustomer_id());
		query.setParameter("service_id", bookingUpdateDto.getService_id());
		query.setParameter("decoration_type", bookingUpdateDto.getDecoration_type());
		query.setParameter("theme_type", bookingUpdateDto.getTheme_type());
		query.setParameter("venue", bookingUpdateDto.getVenue());
		query.setParameter("area", bookingUpdateDto.getArea());
		query.setParameter("booking_date", bookingUpdateDto.getBooking_date());
		query.setParameter("guests_count", bookingUpdateDto.getGuests_count());
		query.setParameter("event_date", bookingUpdateDto.getEvent_date());
		query.setParameter("event_time", bookingUpdateDto.getEvent_time());
		query.setParameter("music", bookingUpdateDto.getMusic());
		query.setParameter("remark", bookingUpdateDto.getRemark());
		
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Failed to update booking details." , e);
			}	
	}

	@SuppressWarnings("unchecked")
	public List<BookingModel> getidBooking(String booking_id){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_getId", BookingModel.class)
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.setParameter("booking_id", booking_id);
		
		List<BookingModel> list = query.getResultList();
		String result =(String) query.getOutputParameterValue("result");
		 System.out.println(result); 
		return list;
	}
	
	public String deleteBooking(String booking_id) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_delete")
				.registerStoredProcedureParameter("booking_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		query.setParameter("booking_id", booking_id);
		
		try {
			query.execute();
	          return (String) query.getOutputParameterValue("result");
		}catch(Exception e) {
			throw new RuntimeException("Failed to delete Your booking." , e);
		}
	}
	
	 @SuppressWarnings("unchecked")
		public List<BookingModel> getAllBooking(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_all", BookingModel.class);
			
			query.execute();
			return query.getResultList();
		}
}

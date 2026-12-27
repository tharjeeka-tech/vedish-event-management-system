package ISR.Vedish_Events.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking_table")
public class BookingModel {
	
	@Id
	private String booking_id;
	private String customer_id;
	private String service_id;
	private String decoration_type;
	private String theme_type;
	private String venue;
	private String area;
	private String booking_date;
	private String guests_count;
	private String event_date;
	private String event_time;
	private String music;
	private String remark;
	public BookingModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getBooking_id() {
		return booking_id;
	}
	public void setBooking_id(String booking_id) {
		this.booking_id = booking_id;
	}
	public String getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(String customer_id) {
		this.customer_id = customer_id;
	}
	public String getService_id() {
		return service_id;
	}
	public void setService_id(String service_id) {
		this.service_id = service_id;
	}
	public String getDecoration_type() {
		return decoration_type;
	}
	public void setDecoration_type(String decoration_type) {
		this.decoration_type = decoration_type;
	}
	public String getTheme_type() {
		return theme_type;
	}
	public void setTheme_type(String theme_type) {
		this.theme_type = theme_type;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getBooking_date() {
		return booking_date;
	}
	public void setBooking_date(String booking_date) {
		this.booking_date = booking_date;
	}
	public String getGuests_count() {
		return guests_count;
	}
	public void setGuests_count(String guests_count) {
		this.guests_count = guests_count;
	}
	public String getEvent_date() {
		return event_date;
	}
	public void setEvent_date(String event_date) {
		this.event_date = event_date;
	}
	public String getEvent_time() {
		return event_time;
	}
	public void setEvent_time(String event_time) {
		this.event_time = event_time;
	}
	public String getMusic() {
		return music;
	}
	public void setMusic(String music) {
		this.music = music;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	

}

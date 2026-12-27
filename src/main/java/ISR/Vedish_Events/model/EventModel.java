package ISR.Vedish_Events.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "event_arrangement_table")
public class EventModel {
	
	@Id
	private String arrangement_id;
	private String booking_id;
	private String event_incharge;
	private String staffs;
	private String event_date;
	private String description;
	public EventModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getArrangement_id() {
		return arrangement_id;
	}
	public void setArrangement_id(String arrangement_id) {
		this.arrangement_id = arrangement_id;
	}
	public String getBooking_id() {
		return booking_id;
	}
	public void setBooking_id(String booking_id) {
		this.booking_id = booking_id;
	}
	public String getEvent_incharge() {
		return event_incharge;
	}
	public void setEvent_incharge(String event_incharge) {
		this.event_incharge = event_incharge;
	}
	public String getStaffs() {
		return staffs;
	}
	public void setStaffs(String staffs) {
		this.staffs = staffs;
	}
	public String getEvent_date() {
		return event_date;
	}
	public void setEvent_date(String event_date) {
		this.event_date = event_date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	

}

package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class EventUpdateDto {
	
	@NotBlank(message = "Enter the Arrangement ID.")
	private String arrangement_id;
	
	@NotBlank(message = "Enter the Booking ID.")
	private String booking_id;
	
	@NotBlank(message = "Enter the Event Incharge.")
	private String event_incharge;
	
	@NotBlank(message = "Enter the Staffs.")
	private String staffs;
	
	@NotBlank(message = "Enter the Event Date.")
	private String event_date;
	
	@NotBlank(message = "Enter the Description.")
	private String description;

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

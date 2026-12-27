package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class BookingGetIdDto {
	

	@NotBlank(message = "Enter the Booking ID.")
	private String booking_id;

	public String getBooking_id() {
		return booking_id;
	}

	public void setBooking_id(String booking_id) {
		this.booking_id = booking_id;
	}
	
	

}

package ISR.Vedish_Events.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InvoiceUpdateDto {
	
	@NotBlank(message = "Enter the Invoice ID.")
	private String invoice_id;
	
	@NotBlank(message = "Enter the Booking ID.")
	private String booking_id;
	
	 @NotNull(message = "Basic Amount is required")
	 @DecimalMin(value = "0.0", message = "Must be >= 0")
	private BigDecimal basic_amount;
	 
   
	@NotBlank(message = "Enter the Invoice Date.")
	private String invoice_date;

	public String getInvoice_id() {
		return invoice_id;
	}

	public void setInvoice_id(String invoice_id) {
		this.invoice_id = invoice_id;
	}

	public String getBooking_id() {
		return booking_id;
	}

	public void setBooking_id(String booking_id) {
		this.booking_id = booking_id;
	}

	public BigDecimal getBasic_amount() {
		return basic_amount;
	}

	public void setBasic_amount(BigDecimal basic_amount) {
		this.basic_amount = basic_amount;
	}


	public String getInvoice_date() {
		return invoice_date;
	}

	public void setInvoice_date(String invoice_date) {
		this.invoice_date = invoice_date;
	}

	

}

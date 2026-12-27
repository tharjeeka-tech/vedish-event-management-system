package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class InvoiceGetidDto {
	

	@NotBlank(message = "Enter the Invoice ID.")
	private String invoice_id;

	public String getInvoice_id() {
		return invoice_id;
	}

	public void setInvoice_id(String invoice_id) {
		this.invoice_id = invoice_id;
	}
	
	

}

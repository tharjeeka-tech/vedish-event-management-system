package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class PaymentGetidDto {
	
	@NotBlank(message = "Enter the Payment ID.")
	private String payment_id;

	public String getPayment_id() {
		return payment_id;
	}

	public void setPayment_id(String payment_id) {
		this.payment_id = payment_id;
	}
	
	

}

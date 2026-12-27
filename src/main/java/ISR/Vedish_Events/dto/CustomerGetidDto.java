package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class CustomerGetidDto {
	
	@NotBlank(message = "Enter the Customer Id.")
	private String customer_id;

	public String getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(String customer_id) {
		this.customer_id = customer_id;
	}
	
	

}

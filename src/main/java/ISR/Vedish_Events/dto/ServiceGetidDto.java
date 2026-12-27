package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class ServiceGetidDto {

	@NotBlank(message = "Enter the Service ID.")
	private String service_id;

	public String getService_id() {
		return service_id;
	}

	public void setService_id(String service_id) {
		this.service_id = service_id;
	}
	
}

package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class ServiceInsertDto {

	@NotBlank(message = "Enter the Service ID.")
	private String service_id;
	
	@NotBlank(message = "Enter the Service Type.")
	private String service_type;
	
	@NotBlank(message = "Enter the Package Price.")
	private String package_price;
	
	@NotBlank(message = "Enter the Status.")
	private String status;
	
	@NotBlank(message = "Enter the Description.")
	private String description;

	public String getService_id() {
		return service_id;
	}

	public void setService_id(String service_id) {
		this.service_id = service_id;
	}

	public String getService_type() {
		return service_type;
	}

	public void setService_type(String service_type) {
		this.service_type = service_type;
	}

	public String getPackage_price() {
		return package_price;
	}

	public void setPackage_price(String package_price) {
		this.package_price = package_price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
}

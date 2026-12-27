package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;

public class EventGetidDto {
	
	@NotBlank(message = "Enter the Arrangement ID.")
	private String arrangement_id;

	public String getArrangement_id() {
		return arrangement_id;
	}

	public void setArrangement_id(String arrangement_id) {
		this.arrangement_id = arrangement_id;
	}
	
	

}

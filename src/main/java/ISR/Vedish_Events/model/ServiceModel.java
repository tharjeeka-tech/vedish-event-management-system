package ISR.Vedish_Events.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "service_table")
public class ServiceModel {
	
	@Id
	private String service_id;
	private String service_type;
	private String package_price;
	private String status;
	private String description;
	public ServiceModel() {
		super();
		// TODO Auto-generated constructor stub
	}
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

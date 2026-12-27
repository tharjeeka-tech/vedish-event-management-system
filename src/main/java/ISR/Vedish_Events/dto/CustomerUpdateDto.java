package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerUpdateDto {

	@NotBlank(message = "Enter the Customer Id.")
	private String customer_id;
	
	@NotBlank(message = "Enter the Full Name.")
	private String full_name;
	
	@NotBlank(message = "Enter the Phone.")
	private String phone;
	
	@NotBlank(message = "Enter the Email.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String email;
	
	@NotBlank(message = "Enter the Address.")
	private String address;
	
	@NotBlank(message = "Enter the Password.")
	private String password;
	
	@NotBlank(message = "Enter the Register Date.")
	private String register_date;

	public String getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(String customer_id) {
		this.customer_id = customer_id;
	}

	public String getFull_name() {
		return full_name;
	}

	public void setFull_name(String full_name) {
		this.full_name = full_name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRegister_date() {
		return register_date;
	}

	public void setRegister_date(String register_date) {
		this.register_date = register_date;
	}
	
	
}

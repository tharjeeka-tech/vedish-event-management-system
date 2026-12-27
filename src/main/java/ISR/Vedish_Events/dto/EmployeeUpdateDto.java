package ISR.Vedish_Events.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeUpdateDto {
	
	@NotBlank(message = "Enter the Employee ID.")
	private String emp_id;
	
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
	
	@NotBlank(message = "Enter the Role.")
	private String role;
	
	@NotBlank(message = "Enter the Join Date.")
	private String join_date;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getJoin_date() {
		return join_date;
	}

	public void setJoin_date(String join_date) {
		this.join_date = join_date;
	}
	
	

}

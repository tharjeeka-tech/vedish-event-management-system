package ISR.Vedish_Events.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PaymentUpdateDto {
	
	@NotBlank(message = "Enter the Payment ID.")
	private String payment_id;
	
	@NotBlank(message = "Enter the invoice ID.")
	private String invoice_id;
	
	@NotNull(message = "Paid Amount is required")
	@DecimalMin(value = "0.0", message = "Must be >= 0")
	private BigDecimal paid_amount;
	
	@NotBlank(message = "Enter the Payment method.")
	private String payment_method;
	
	@NotBlank(message = "Enter the Status.")
	private String status;
	
	@NotBlank(message = "Enter the Date.")
	private String date;

	public String getPayment_id() {
		return payment_id;
	}

	public void setPayment_id(String payment_id) {
		this.payment_id = payment_id;
	}

	public String getInvoice_id() {
		return invoice_id;
	}

	public void setInvoice_id(String invoice_id) {
		this.invoice_id = invoice_id;
	}

	public BigDecimal getPaid_amount() {
		return paid_amount;
	}

	public void setPaid_amount(BigDecimal paid_amount) {
		this.paid_amount = paid_amount;
	}

	public String getPayment_method() {
		return payment_method;
	}

	public void setPayment_method(String payment_method) {
		this.payment_method = payment_method;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	

}

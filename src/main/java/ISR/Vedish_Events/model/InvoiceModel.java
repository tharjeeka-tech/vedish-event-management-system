package ISR.Vedish_Events.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoice_table")
public class InvoiceModel {
	
	@Id
	private String invoice_id;
	private String booking_id;
	private BigDecimal basic_amount;
	private BigDecimal discount;
	private BigDecimal net_amount;
	private String invoice_date;
	public InvoiceModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getInvoice_id() {
		return invoice_id;
	}
	public void setInvoice_id(String invoice_id) {
		this.invoice_id = invoice_id;
	}
	public String getBooking_id() {
		return booking_id;
	}
	public void setBooking_id(String booking_id) {
		this.booking_id = booking_id;
	}
	public BigDecimal getBasic_amount() {
		return basic_amount;
	}
	public void setBasic_amount(BigDecimal basic_amount) {
		this.basic_amount = basic_amount;
	}
	public BigDecimal getDiscount() {
		return discount;
	}
	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}
	public BigDecimal getNet_amount() {
		return net_amount;
	}
	public void setNet_amount(BigDecimal net_amount) {
		this.net_amount = net_amount;
	}
	public String getInvoice_date() {
		return invoice_date;
	}
	public void setInvoice_date(String invoice_date) {
		this.invoice_date = invoice_date;
	}
	
	
	

}

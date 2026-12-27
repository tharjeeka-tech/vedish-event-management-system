package ISR.Vedish_Events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;

import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import ISR.Vedish_Events.dto.InvoiceGetidDto;
import ISR.Vedish_Events.dto.InvoiceInsertDto;
import ISR.Vedish_Events.dto.InvoiceUpdateDto;
import ISR.Vedish_Events.model.InvoiceModel;
import ISR.Vedish_Events.repository.InvoiceRepository;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class InvoiceController {
	
	@Autowired
	private InvoiceRepository invoiceRepository;
	
	@GetMapping("/invoice")
	public String invoice(Model model) {
		model.addAttribute("insertDto", new InvoiceInsertDto());
		return "Invoice";
	}
	
	@PostMapping("/invoiceAdd")
	public String invoiceAdd(Model model,
			@Valid @ModelAttribute("insertDto") InvoiceInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			return "Invoice";
		}
		
		String res = invoiceRepository.insertInvoice(insertDto.getBooking_id(),
				insertDto.getBasic_amount(), insertDto.getInvoice_date());
		  if (res != null &&
			        res.toLowerCase().contains("record created successfully")) {

			        redirectAttributes.addFlashAttribute("res", res);
			        return "redirect:/invoice";
			    }

			    model.addAttribute("res", res);
			    return "Invoice";
	}
	
	@GetMapping("/invoiceReset")
	public String invoiceReset(Model model) {
		model.addAttribute("getidDto", new InvoiceGetidDto());
		model.addAttribute("updateDto", new InvoiceUpdateDto());
		return "InvoiceReset";
	}
	
	@PostMapping("/invoiceSearch")
	public String invoiceSearch(Model model,
			@Valid @ModelAttribute("getidDto") InvoiceGetidDto getidDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new InvoiceUpdateDto());
			return "InvoiceReset";	
		}
		
		try {
			List<InvoiceModel> invoices = invoiceRepository.getInvoice(getidDto.getInvoice_id());
			   if(invoices == null || invoices.isEmpty()) {
				   redirectAttributes.addFlashAttribute("res", "This id is not found");
				   return "redirect:/invoiceReset"; 
			   }
			
			   InvoiceModel invoice = invoices.get(0);
			   InvoiceUpdateDto updateDto = new InvoiceUpdateDto();
			   
			   updateDto.setInvoice_id(invoice.getInvoice_id());
			   updateDto.setBooking_id(invoice.getBooking_id());
			   updateDto.setBasic_amount(invoice.getBasic_amount());
			   updateDto.setInvoice_date(invoice.getInvoice_date());
			   
			   model.addAttribute("getidDto", getidDto);
		       model.addAttribute("updateDto", updateDto);
		       model.addAttribute("res", "Invoice found successfully.");
			   return "InvoiceReset";	
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getidDto", new InvoiceGetidDto());
			model.addAttribute("updateDto", new InvoiceUpdateDto());
			model.addAttribute("res", "Search failed.");
			return "InvoiceReset";
		}	
	}
	
	@PostMapping("/invoiceUpdate")
	public String invoiceUpdate(Model model,
			@Valid @ModelAttribute("updateDto") InvoiceUpdateDto updateDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getidDto", new InvoiceGetidDto());
		    model.addAttribute("updateDto", updateDto);
			return "InvoiceReset";
		}
		
		try {
			String res = invoiceRepository.updateInvoice(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/invoiceReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getidDto", new InvoiceGetidDto());
			model.addAttribute("updateDto", new InvoiceUpdateDto());
			model.addAttribute("res", "Failed to update.");
			return "InvoiceReset";
		}
	}
	
	@PostMapping("/invoiceDelete")
	public String invoiceDelete(Model model,
			@RequestParam("invoice_id") String invoice_id,
			RedirectAttributes redirectAttributes) {
		
		try {
		   String res = invoiceRepository.deleteInvoice(invoice_id);
		   redirectAttributes.addFlashAttribute("res", res);
		   return "redirect:/invoiceReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getidDto", new InvoiceGetidDto());
			model.addAttribute("updateDto", new InvoiceUpdateDto());
			model.addAttribute("res", "Failed to delete.");
			return "InvoiceReset";
		}
	}
	
	
	@GetMapping("/invoiceGetAll")
	public String invoiceGetAll(Model model) {

	    List<InvoiceModel> invoiceList =
	            invoiceRepository.getAllInvoice();

	    model.addAttribute("invoiceList", invoiceList);

	    return "InvoiceList";
	}
	
	@GetMapping("/invoicePdf/{invoice_id}")
	public void invoicePdf(@PathVariable("invoice_id") String invoice_id,
	                       HttpServletResponse response) throws Exception {

	    InvoiceModel invoice = invoiceRepository.getInvoiceById(invoice_id);
		    if (invoice == null) {
		        throw new RuntimeException("Invoice not found: " + invoice_id);
		    }

	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment; filename=invoice.pdf");

	    Document document = new Document(PageSize.A4);
	    PdfWriter.getInstance(document, response.getOutputStream());
	    document.open();
	    
		/* logo */
	    Image logo = Image.getInstance("src/main/resources/static/images/logo.png");
	    logo.scaleToFit(80, 80);
	    logo.setAlignment(Image.ALIGN_CENTER);
	    document.add(logo);
	    
		/* campany name */
	    Font titleFont = new Font( Font.FontFamily.HELVETICA, 22, Font.BOLD);

	    Paragraph title = new Paragraph("VEDISH EVENTS",titleFont);
	    title.setAlignment(Element.ALIGN_CENTER);
	    document.add(title);
	    Paragraph subTitle = new Paragraph("Making Every Celebration Memorable");
	    subTitle.setAlignment(Element.ALIGN_CENTER);
	    document.add(subTitle);
	    document.add(new Paragraph(" "));	    


	  /*  invoice details*/
	    PdfPTable details = new PdfPTable(2);

	    details.setWidthPercentage(100);
	    details.addCell("Invoice ID");
	    details.addCell(invoice.getInvoice_id());
	    details.addCell("Booking ID");
	    details.addCell(invoice.getBooking_id());
	    details.addCell("Invoice Date");
	    details.addCell(invoice.getInvoice_date());
	    document.add(details);
	    document.add(new Paragraph(" "));
	    
	    
	   /* event*/
	    Paragraph eventTitle = new Paragraph("Event Details");

	    document.add(eventTitle);
	    document.add(new Paragraph(" "));
	    
	    PdfPTable eventTable = new PdfPTable(3);
	    eventTable.setWidthPercentage(100);
	    eventTable.addCell("Description");
	    eventTable.addCell("Qty");
	    eventTable.addCell("Amount");
	    eventTable.addCell("Event Package");
	    eventTable.addCell("1");
	    eventTable.addCell(invoice.getBasic_amount().toString());
	    document.add(eventTable);
	    document.add(new Paragraph(" "));
	    
	   /* amount*/
	    PdfPTable amountTable =new PdfPTable(2);
	    amountTable.setWidthPercentage(40);
	    amountTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    amountTable.addCell("Basic Amount");
	    amountTable.addCell(invoice.getBasic_amount().toString());
	    amountTable.addCell("Discount");
	    amountTable.addCell(invoice.getDiscount().toString());
	    amountTable.addCell("Net Amount");
	    amountTable.addCell(invoice.getNet_amount().toString());
	    document.add(amountTable);
	    document.add(new Paragraph(" "));
	    
	   /* footer*/
	    Paragraph thanks =new Paragraph("Thank You For Choosing Vedish Events");

	    thanks.setAlignment(Element.ALIGN_CENTER);
	    document.add(thanks);
	    document.add(new Paragraph(" "));

	    Paragraph sign = new Paragraph("Authorized Signature");
	    sign.setAlignment(Element.ALIGN_RIGHT);
	    document.add(sign);
	    document.close();
	}
}



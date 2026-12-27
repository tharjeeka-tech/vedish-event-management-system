package ISR.Vedish_Events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ISR.Vedish_Events.dto.PaymentGetidDto;
import ISR.Vedish_Events.dto.PaymentInsertDto;
import ISR.Vedish_Events.dto.PaymentUpdateDto;
import ISR.Vedish_Events.model.PaymentModel;
import ISR.Vedish_Events.repository.PaymentRepository;
import jakarta.validation.Valid;

@Controller
public class PaymentController {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	@GetMapping("/payment")
	public String payment(Model model) {
		model.addAttribute("insertDto", new PaymentInsertDto());
		return "Payment";
	}

	@PostMapping("/paymentAdd")
	public String paymentAdd(Model model,
			@Valid @ModelAttribute("insertDto") PaymentInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			return "Payment";
		}

		
		String res = paymentRepository.insertInsert(insertDto.getInvoice_id(),
													insertDto.getPaid_amount(),
													insertDto.getPayment_method(),
													insertDto.getStatus(), insertDto.getDate() );
		
		     if(res != null &&
				        res.toLowerCase().contains("record created successfully")) {
		    	 redirectAttributes.addFlashAttribute("res", res);
		    	 return "redirect:/payment";
		     }
		    	 model.addAttribute("res", res);
		 		return "Payment";	     
	}
	
	
	@GetMapping("/paymentReset")
	public String paymentReset(Model model) {
		model.addAttribute("getidDto", new PaymentGetidDto());
		model.addAttribute("updateDto", new PaymentUpdateDto());
		return "PaymentReset";
	}
	
	@PostMapping("/paymentSearch")
	public String paymentSearch(Model model,
			@Valid @ModelAttribute("getidDto") PaymentGetidDto getidDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		  if(result.hasErrors()) {
			  model.addAttribute("updateDto", new PaymentUpdateDto());
			  return "PaymentReset";  
		  }
		  
		  try {
			  List<PaymentModel> payments = paymentRepository.getidPayment(getidDto.getPayment_id());
			     if(payments==null || payments.isEmpty()) {
			    	 redirectAttributes.addFlashAttribute("res", "This ID is not found");
			    	 return "redirect:/paymentReset";
			     }
			     
			     PaymentModel payment = payments.get(0);
			     PaymentUpdateDto updateDto = new PaymentUpdateDto();
			     
			     updateDto.setPayment_id(payment.getPayment_id());
			     updateDto.setInvoice_id(payment.getInvoice_id());
			     updateDto.setPaid_amount(payment.getPaid_amount());
			     updateDto.setPayment_method(payment.getPayment_method());
			     updateDto.setStatus(payment.getStatus());
			     updateDto.setDate(payment.getDate());
			     
			     model.addAttribute("getidDto", getidDto);
			     model.addAttribute("updateDto", updateDto);
			     model.addAttribute("res", "Payment details fetched successfully");
			  
			  return "PaymentReset";
			  
		  }catch(Exception e) {
			  e.printStackTrace();
			  model.addAttribute("res", "Search failed");
		        model.addAttribute("getidDto", new PaymentGetidDto());
		        model.addAttribute("updateDto", new PaymentUpdateDto());
			  return "PaymentReset";
		  }		
	}
	
	@PostMapping("/paymentUpdate")
	public String paymentUpdate(Model model,
			@Valid @ModelAttribute("updateDto") PaymentUpdateDto updateDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		  if(result.hasErrors()) {
			  model.addAttribute("getidDto", new PaymentGetidDto());
			  model.addAttribute("updateDto", updateDto);
			  return "PaymentReset"; 
		  }
		  try {
			  String res = paymentRepository.updatePayment(updateDto);
			  redirectAttributes.addFlashAttribute("res", res);
			  return "redirect:/paymentReset";
		  }
		  catch(Exception e) {
			 e.printStackTrace();
			 model.addAttribute("res", "Failed to Update.");
		     model.addAttribute("getidDto", new PaymentGetidDto());
		     model.addAttribute("updateDto", new PaymentUpdateDto());
			  return "PaymentReset";
			 
		  }
	}
	
	@PostMapping("/paymentDelete")
	public String paymentDelete(Model model,
			@RequestParam("payment_id") String payment_id,
			RedirectAttributes redirectAttributes) {
		
		try {
			String res = paymentRepository.deletePayment(payment_id);
			 redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/paymentReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			 model.addAttribute("res", "Failed to Delete.");
		     model.addAttribute("getidDto", new PaymentGetidDto());
		     model.addAttribute("updateDto", new PaymentUpdateDto());
			 return "PaymentReset";
		}
	}
}

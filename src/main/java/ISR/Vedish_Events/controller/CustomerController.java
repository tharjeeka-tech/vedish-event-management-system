package ISR.Vedish_Events.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import ISR.Vedish_Events.dto.CustomerGetidDto;
import ISR.Vedish_Events.dto.CustomerInsertDto;
import ISR.Vedish_Events.dto.CustomerLoginDto;
import ISR.Vedish_Events.dto.CustomerUpdateDto;
import ISR.Vedish_Events.model.CustomerModel;
import ISR.Vedish_Events.model.ServiceModel;
import ISR.Vedish_Events.repository.CustomerRepository;
import ISR.Vedish_Events.repository.ServiceRepository;
import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class CustomerController {

	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private ServiceRepository ServiceRepository;
	
	@GetMapping("/cusSignup")	
	public String customerSignup(Model model) {
		model.addAttribute("insertDto", new CustomerInsertDto());
		return "CustomerSignup";
	}
	
	@PostMapping("/cusAdd")
	public String cusAdd(Model model,
			@Valid @ModelAttribute("insertDto") CustomerInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes ) {
		
		if(result.hasErrors()) {
			return "CustomerSignup";
		}
	
		 String cPassword;
		    try {
		       cPassword = AES.encrypt(insertDto.getPassword());
		    }
		    catch (Exception e) {
		        model.addAttribute("res", "Encryption failed");
		        return "CustomerSignup";
		    }	
		    
		  String res = customerRepository.insertCustomer(insertDto.getFull_name(),
														  insertDto.getPhone(),
														  insertDto.getEmail(),
														  insertDto.getAddress(),
														  cPassword,
														  insertDto.getRegister_date());  
		  if(res != null &&
		       res.toLowerCase().contains("record created successfully")) {
		        redirectAttributes.addFlashAttribute("res", res);
		        return "redirect:/cusSignup";
		    }
		    else {
		        model.addAttribute("res", res);
		        return "CustomerSignup";
		    } 		
	}
	
	@GetMapping("/cusSignin")	
	public String customerSignin(Model model) {
		model.addAttribute("loginDto", new CustomerLoginDto());
		return "CustomerSignin";
	}
	
	@PostMapping("/cusLogin")
	public String cusLogin(Model model,
	        @Valid @ModelAttribute("loginDto") CustomerLoginDto loginDto,
	        BindingResult result,
	        HttpSession session) {

	    if (result.hasErrors()) {
	        return "CustomerSignin";
	    }

	    String cPassword;

	    try {
	        cPassword = AES.encrypt(loginDto.getPassword());
	    } catch (Exception e) {
	        model.addAttribute("res", "Encryption failed");
	        return "CustomerSignin";
	    }

	    Map<String, String> res =
	            customerRepository.loginCustomer(loginDto.getEmail(), cPassword);

	    if (res != null &&
	        "LOGIN SUCCESSFULLY".equalsIgnoreCase(res.get("result"))) {

	    	session.setAttribute("customer_id", res.get("customer_id"));
	    	session.setAttribute("full_name", res.get("full_name"));

	        return "redirect:/cusDashboard";
	    }

	    model.addAttribute("res", "Invalid Email or Password");
	    model.addAttribute("loginDto", loginDto);

	    return "CustomerSignin";
	}

	@GetMapping("/cusLogout")
	public String customerLogout(HttpSession session) {
	    session.invalidate();
	    return "redirect:/cusSignin";
	}
	
	@GetMapping("/cusReset")	
	public String customerReset(Model model) {
		model.addAttribute("getidDto", new CustomerGetidDto());
		model.addAttribute("updateDto", new CustomerUpdateDto());
		return "CustomerReset";
	}
	
	@PostMapping("/cusSearch")
	public String cusSearch(Model model,
			@Valid @ModelAttribute("getidDto") CustomerGetidDto getidDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new CustomerUpdateDto());
			return "CustomerReset";
		}
		
		try {
			List<CustomerModel> customers = customerRepository.getidCustomer(getidDto.getCustomer_id());
			  if(customers==null || customers.isEmpty()) {
				  redirectAttributes.addAttribute("res", "This id is not found");
				  return "redirect:/cusReset";
			  }
			  
			  CustomerModel customer = customers.get(0);
			  CustomerUpdateDto updateDto = new CustomerUpdateDto();
			  
			  updateDto.setCustomer_id(customer.getCustomer_id());
			  updateDto.setFull_name(customer.getFull_name());
			  updateDto.setPhone(customer.getPhone());
			  updateDto.setEmail(customer.getEmail());
			  updateDto.setAddress(customer.getAddress());
			  updateDto.setPassword(customer.getPassword());
			  updateDto.setRegister_date(customer.getRegister_date());
			  
			  model.addAttribute("updateDto", updateDto);
			  model.addAttribute("res", "Customer found successfully");			  
				return "CustomerReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getidDto", new CustomerGetidDto());
			model.addAttribute("updateDto", new CustomerUpdateDto());
			model.addAttribute("res", "Search failed.");
			return "CustomerReset";
		}			
	}
	
	@PostMapping("/cusUpdate")
	public String cusUpdate(Model model,
			@Valid @ModelAttribute("updateDto") CustomerUpdateDto  updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		

		if(result.hasErrors()) {
			model.addAttribute("getidDto", new CustomerGetidDto());
			return "CustomerReset";
		}
		
		try {
	        String cPassword = AES.encrypt(updateDto.getPassword());
	        updateDto.setPassword(cPassword);

	    } catch (Exception e) {
	        model.addAttribute("res", "Encryption failed");
	        model.addAttribute("getidDto", new CustomerGetidDto());
	        return "CustomerReset";
	    }

		
		 try {
			String res = customerRepository.updateCustomer(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/cusReset";
		 }
		 catch(Exception e){
			 e.printStackTrace();
			 model.addAttribute("res", "Update failed.");
			 model.addAttribute("getidDto", new CustomerGetidDto());
			 model.addAttribute("updateDto", updateDto);			
				return "CustomerReset";
		 }	
	}
	
	@PostMapping("/cusDelete")
	public String cusDelete(Model model,
	        @RequestParam("customer_id") String customer_id,
	        RedirectAttributes redirectAttributes) {
		try {
			String res = customerRepository.deleteCustomer(customer_id);
			redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/cusReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Failed to Delete");
			model.addAttribute("getidDto", new CustomerGetidDto());
			model.addAttribute("updateDto", new CustomerUpdateDto());
			return "CustomerReset";
		}	
	}
	
	@GetMapping("/cusDashboard")	
	public String customerDashboard(@RequestParam(required = false) String service_id, Model model,
			HttpSession session) {
		
		String name= (String) session.getAttribute("full_name");
			    if(name== null) {
			    	return "redirect:/cusSignin";
			    }	    
	  
	 List<ServiceModel> serviceList = ServiceRepository.getAllServices();
	    model.addAttribute("serviceList", serviceList);
	    
	    if (service_id != null) {
            List<ServiceModel> list = ServiceRepository.serviceGetId(service_id);
            if (!list.isEmpty()) {
                model.addAttribute("selectedService", list.get(0));
            }
        }
        model.addAttribute("name", name);
	 
		return "CustomerDashboard";
	}
	
	
}

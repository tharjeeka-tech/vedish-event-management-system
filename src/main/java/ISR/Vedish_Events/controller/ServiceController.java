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

import ISR.Vedish_Events.dto.ServiceGetidDto;
import ISR.Vedish_Events.dto.ServiceInsertDto;
import ISR.Vedish_Events.model.ServiceModel;
import ISR.Vedish_Events.repository.ServiceRepository;
import jakarta.validation.Valid;

@Controller
public class ServiceController {
	
	@Autowired
	private ServiceRepository serviceRepository;

	@GetMapping("/service")
	public String service(Model model) {
		model.addAttribute("getidDto", new ServiceGetidDto());
		model.addAttribute("insertDto", new ServiceInsertDto());
		model.addAttribute("updateDto", new ServiceInsertDto());
		return "Service";
	}
	
	@PostMapping("/serviceAdd")
	public String serviceAdd(Model model,
			@Valid @ModelAttribute("insertDto") ServiceInsertDto insertDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getidDto", new ServiceGetidDto());
			model.addAttribute("updateDto", new ServiceInsertDto());
			return "Service";
		}
		
		String res = serviceRepository.insertService(insertDto.getService_id(),
													insertDto.getService_type(), 
													insertDto.getPackage_price(), 
													insertDto.getStatus(), 
													insertDto.getDescription());
		
		   if(res != null &&
		       res.toLowerCase().contains("record created successfully")) {
		        redirectAttributes.addFlashAttribute("res", res);
		        return "redirect:/service";
		    }
		    else {
		    	model.addAttribute("getidDto", new ServiceGetidDto());
				model.addAttribute("updateDto", new ServiceInsertDto());
		        model.addAttribute("res", res);
		        return "Service";
		    }
		
	}
	
	  @PostMapping("/serviceSearch")
	   public String serviceSearch(Model model,
			   @Valid @ModelAttribute("getidDto") ServiceGetidDto getidDto,
			   BindingResult result, RedirectAttributes redirectAttributes) {
		  
		  if(result.hasErrors()) {
			  model.addAttribute("insertDto", new ServiceInsertDto());
			  model.addAttribute("updateDto", new ServiceInsertDto());
			  return "Service";  
		  }
		  
		  try {
			  List<ServiceModel> services = serviceRepository.serviceGetId(getidDto.getService_id());
			    if(services==null || services.isEmpty()) {
			    	redirectAttributes.addFlashAttribute("res", "This id is not found");
			    	return "redirect:/service";
			    }
			    
			    ServiceModel service = services.get(0);
			    
			    ServiceInsertDto updateDto = new ServiceInsertDto();
			    updateDto.setService_id(service.getService_id());
			    updateDto.setService_type(service.getService_type());
			    updateDto.setPackage_price(service.getPackage_price());
			    updateDto.setStatus(service.getStatus());
			    updateDto.setDescription(service.getDescription());
			    
			    model.addAttribute("insertDto", new ServiceInsertDto());
			    model.addAttribute("getidDto", getidDto);
			    model.addAttribute("updateDto", updateDto);
			    model.addAttribute("res", "This id is found successfully");

			    return "Service";
		  }
		  catch(Exception e) {
			  e.printStackTrace();
			  model.addAttribute("getidDto", new ServiceGetidDto());
				model.addAttribute("insertDto", new ServiceInsertDto());
				model.addAttribute("updateDto", new ServiceInsertDto());
			  model.addAttribute("res", "Search faild.");
			
			  return "Service";
		  }
		   
	   } 
	
	  @PostMapping("/serviceUpdate")
	public String serviceUpdate(Model model,
			@Valid @ModelAttribute("updateDto") ServiceInsertDto updateDto,
			BindingResult result , RedirectAttributes redirectAttributes) {
		
		  if(result.hasErrors()) {
			  model.addAttribute("getidDto", new ServiceGetidDto());
			  model.addAttribute("insertDto", new ServiceInsertDto());
			  return "Service";  
		  }
		  
		  
		  try {
			  String res = serviceRepository.updateService(updateDto);
				  if(res != null && res.toLowerCase().contains("updated successfully")) {
							redirectAttributes.addFlashAttribute("res", res);
				  }				  
			  return  "redirect:/service";
		  }
		  catch(Exception e){
			 e.printStackTrace();
			 model.addAttribute("updateDto", updateDto);
			 model.addAttribute("getidDto", new ServiceGetidDto());
			 model.addAttribute("insertDto", new ServiceInsertDto());
			  model.addAttribute("res", "Failed to Update.");
			  return "Service";  
		  }		  		
	}
	  
	  @PostMapping("/serviceDelete")
	  public String serviceDelete(Model model,
			  @RequestParam("service_id") String service_id,
			  RedirectAttributes redirectAttributes) {
		  
		  try{
			  String res = serviceRepository.serviceDelete(service_id);
			  redirectAttributes.addFlashAttribute("res", res);
			  return  "redirect:/service"; 
		  }
		  catch(Exception e) {
			  e.printStackTrace();
			  model.addAttribute("res", "Delete failed.");
			  model.addAttribute("getidDto", new ServiceGetidDto());
				model.addAttribute("insertDto", new ServiceInsertDto());
				model.addAttribute("updateDto", new ServiceInsertDto());
				 return "Service"; 
		  }
		  
	  }
	
	
}

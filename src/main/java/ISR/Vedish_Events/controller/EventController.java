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

import ISR.Vedish_Events.dto.EventGetidDto;
import ISR.Vedish_Events.dto.EventInsertDto;
import ISR.Vedish_Events.dto.EventUpdateDto;
import ISR.Vedish_Events.model.EmployeeModel;
import ISR.Vedish_Events.model.EventModel;

import ISR.Vedish_Events.repository.EmployeeRepository;
import ISR.Vedish_Events.repository.EventRepository;
import jakarta.validation.Valid;

@Controller
public class EventController {
	
	@Autowired
  private EventRepository eventRepository;
	
	@Autowired
	private EmployeeRepository employeeRepository;
	

	@GetMapping("/event")
	public String eventAdd(Model model) {
		model.addAttribute("insertDto", new EventInsertDto());
		List<EmployeeModel> coordinatorList =
		        employeeRepository.getEmployeesByRole("Event-coordinator");
		    model.addAttribute("coordinatorList", coordinatorList);
		    
		return "Event";
	}
	
	@PostMapping("/eventAdd")
	public String eventAdd(Model model,
	        @Valid @ModelAttribute("insertDto") EventInsertDto insertDto,
	        BindingResult result,
	        RedirectAttributes redirectAttributes) {
		
		      List<EmployeeModel> coordinatorList =
    	        employeeRepository.getEmployeesByRole("Event-coordinator");

	    if (result.hasErrors()) {    	
	        model.addAttribute("coordinatorList", coordinatorList);
	        return "Event";
	    }

	    String res = eventRepository.eventInsert(
	            insertDto.getBooking_id(),
	            insertDto.getEvent_incharge(),
	            insertDto.getStaffs(),
	            insertDto.getEvent_date(),
	            insertDto.getDescription());

	    if (res != null &&
	            res.toLowerCase().contains("record created successfully")) {

	        redirectAttributes.addFlashAttribute("res", res);

	        return "redirect:/event";
	    }
	    model.addAttribute("coordinatorList", coordinatorList);
	    model.addAttribute("res", res);
	    return "Event";
	}
	
	@GetMapping("/eventReset")
	public String eventReset(Model model) {
		model.addAttribute("getidDto", new EventGetidDto());
		model.addAttribute("updateDto", new EventUpdateDto());
		
		 List<EmployeeModel> coordinatorList =
		            employeeRepository.getEmployeesByRole("Event-coordinator");
		 model.addAttribute("coordinatorList", coordinatorList); 
		return "EventReset";
	}
	
	@PostMapping("/eventSearch")
	public String eventSearch(Model model,
			@Valid @ModelAttribute("getidDto") EventGetidDto getidDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		 List<EmployeeModel> coordinatorList =
		            employeeRepository.getEmployeesByRole("Event-coordinator");
		 model.addAttribute("coordinatorList", coordinatorList); 
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new EventUpdateDto());
			return "EventReset";
		}
		
		try {
		List<EventModel> events = eventRepository.eventGetid(getidDto.getArrangement_id());
		   if(events == null || events.isEmpty()) {
			   redirectAttributes.addFlashAttribute("res", "This id is not found");
				  return "redirect:/eventReset";
		   }
		   
		   EventModel event = events.get(0);
		   EventUpdateDto  updateDto = new EventUpdateDto();
		   
		   updateDto.setArrangement_id(event.getArrangement_id());
		   updateDto.setBooking_id(event.getBooking_id());
		   updateDto.setEvent_incharge(event.getEvent_incharge());
		   updateDto.setStaffs(event.getStaffs());
		   updateDto.setEvent_date(event.getEvent_date());
		   updateDto.setDescription(event.getDescription());
		   
		    model.addAttribute("getidDto", getidDto);
	        model.addAttribute("updateDto", updateDto);
	        model.addAttribute("res", "Event found successfully.");
			  return "EventReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			  model.addAttribute("getidDto", new EventGetidDto());
		      model.addAttribute("updateDto", new EventUpdateDto());
		      model.addAttribute("res", "Search failed.");
			return "EventReset";	
		}			
	}
	
	@PostMapping("/eventUpdate")
	public String eventUpdate(Model model,
			@Valid @ModelAttribute("updateDto") EventUpdateDto updateDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		 List<EmployeeModel> coordinatorList =
		            employeeRepository.getEmployeesByRole("Event-coordinator");
		 model.addAttribute("coordinatorList", coordinatorList); 
		
		if(result.hasErrors()) {
		    model.addAttribute("getidDto", new EventGetidDto());
		    model.addAttribute("updateDto", updateDto);
		    return "EventReset";
		}
		
		try {
			String res = eventRepository.eventUpdate(updateDto);
			 redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/eventReset";
		}
		catch(Exception e) {
			 e.printStackTrace();
			 model.addAttribute("res", "Update failed.");
		     model.addAttribute("updateDto", updateDto);
		     model.addAttribute("getidDto", new EventGetidDto());
			 return "EventReset";
		}			
	}
	
	@PostMapping("/eventDelete")
	public String eventDelete(Model model,
	        @RequestParam("arrangement_id") String arrangement_id,
	        RedirectAttributes redirectAttributes) {
		

	    try {
	        String res = eventRepository.eventDelete(arrangement_id);
	        redirectAttributes.addFlashAttribute("res", res);
	        return "redirect:/eventReset";

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        List<EmployeeModel> coordinatorList =
		            employeeRepository.getEmployeesByRole("Event-coordinator");
		 model.addAttribute("coordinatorList", coordinatorList); 
		 
		 
	        model.addAttribute("getidDto", new EventGetidDto());
			model.addAttribute("updateDto", new EventUpdateDto());
			return  "EventReset";
	    }

	}
}

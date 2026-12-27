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

import ISR.Vedish_Events.dto.BookingGetIdDto;
import ISR.Vedish_Events.dto.BookingInsertDto;
import ISR.Vedish_Events.dto.BookingUpdateDto;
import ISR.Vedish_Events.model.BookingModel;
import ISR.Vedish_Events.model.ServiceModel;
import ISR.Vedish_Events.repository.BookingRepository;
import ISR.Vedish_Events.repository.ServiceRepository;
import jakarta.validation.Valid;

@Controller
public class BookingController {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private ServiceRepository serviceRepository;
	
	@GetMapping("/booking")
	public String booking(Model model) {
		model.addAttribute("insertDto", new BookingInsertDto());
		
		List<ServiceModel> services = serviceRepository.getAllServices();
	    model.addAttribute("services", services);
	    
		return "Booking";
	}
	@PostMapping("/bookingAdd")
	public String bookingAdd(
	        Model model,
	        @Valid @ModelAttribute("insertDto") BookingInsertDto insertDto,
	        BindingResult result,
	        RedirectAttributes redirectAttributes) {

	    if(result.hasErrors()) {

	        model.addAttribute("services",
	                serviceRepository.getAllServices());

	        return "Booking";
	    }

	    String res = bookingRepository.insertBooking(
	            insertDto.getCustomer_id(),
	            insertDto.getService_id(),
	            insertDto.getDecoration_type(),
	            insertDto.getTheme_type(),
	            insertDto.getVenue(),
	            insertDto.getArea(),
	            insertDto.getBooking_date(),
	            insertDto.getGuests_count(),
	            insertDto.getEvent_date(),
	            insertDto.getEvent_time(),
	            insertDto.getMusic(),
	            insertDto.getRemark());

	    System.out.println("Booking Result : " + res);

	    redirectAttributes.addFlashAttribute("res", res);

	    return "redirect:/booking";
	}
	
	@GetMapping("/bookingReset")
	public String bookingReset(Model model) {
		model.addAttribute("getIdDto", new  BookingGetIdDto());
		model.addAttribute("updateDto", new BookingUpdateDto());
		
		List<ServiceModel> services = serviceRepository.getAllServices();
	    model.addAttribute("services", services);
		return "BookingReset";
	}
	
	@PostMapping("/bookingSearch")
	public String bookingSearch(Model model,
			@Valid @ModelAttribute("getIdDto") BookingGetIdDto getIdDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		List<ServiceModel> services = serviceRepository.getAllServices();
	    model.addAttribute("services", services);
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new BookingUpdateDto());
			return "BookingReset";
		}
		
		try {
		List<BookingModel> bookings = bookingRepository.getidBooking(getIdDto.getBooking_id());	
		  if(bookings==null || bookings.isEmpty()) {
			  model.addAttribute("updateDto", new BookingUpdateDto());
			  model.addAttribute("res", "Booking ID not found");
			  return "redirect:/bookingReset";
		  }
		  
		  BookingModel booking = bookings.get(0);
		  BookingUpdateDto updateDto = new BookingUpdateDto();
		  
		  updateDto.setBooking_id(booking.getBooking_id());
		  updateDto.setCustomer_id(booking.getCustomer_id());
		  updateDto.setService_id(booking.getService_id());
		  updateDto.setDecoration_type(booking.getDecoration_type());
		  updateDto.setTheme_type(booking.getTheme_type());
		  updateDto.setVenue(booking.getVenue());
		  updateDto.setArea(booking.getArea());
		  updateDto.setBooking_date(booking.getBooking_date());
		  updateDto.setGuests_count(booking.getGuests_count());
		  updateDto.setEvent_date(booking.getEvent_date());
		  updateDto.setEvent_time(booking.getEvent_time());
		  updateDto.setMusic(booking.getMusic());
		  updateDto.setRemark(booking.getRemark());
		  
		  model.addAttribute("updateDto", updateDto);
		  model.addAttribute("res", "Successfully fetch the datas");
		  return "BookingReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("getIdDto", new  BookingGetIdDto());
			model.addAttribute("updateDto", new BookingUpdateDto());
            model.addAttribute("res", "Error while fetching booking details");
			return "BookingReset";
		}
	}
	
	@PostMapping("/bookingUpdate")
	public String bookingUpdate(Model model,
		@Valid @ModelAttribute("updateDto") BookingUpdateDto updateDto,
		BindingResult result, RedirectAttributes redirectAttributes) {
	
		List<ServiceModel> services = serviceRepository.getAllServices();
	    model.addAttribute("services", services);
		
			if(result.hasErrors()) {
				model.addAttribute("getIdDto", new  BookingGetIdDto());
				return "BookingReset";
			}
		
		try {
			String res = bookingRepository.updateBooking(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			return "redirect:/bookingReset";
		}	
		catch(Exception e) {
			e.printStackTrace();
			 model.addAttribute("res", "Update failed.");
			model.addAttribute("getIdDto", new  BookingGetIdDto());
			model.addAttribute("updateDto", new BookingUpdateDto());
			return "BookingReset";
		}
	}
	
	@PostMapping("/bookingDelete")
	public String bookingDelete(Model model,
			@RequestParam("booking_id") String booking_id,
			RedirectAttributes redirectAttributes) {
		try {
			String res = bookingRepository.deleteBooking(booking_id);
			redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/bookingReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Failed to Delete");

			List<ServiceModel> services = serviceRepository.getAllServices();
		    model.addAttribute("services", services);
		    
			model.addAttribute("getIdDto", new  BookingGetIdDto());
			model.addAttribute("updateDto", new BookingUpdateDto());
			return "BookingReset";
		}	
	}
	
}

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

import ISR.Vedish_Events.dto.EmployeeGetidDto;
import ISR.Vedish_Events.dto.EmployeeInsertDto;
import ISR.Vedish_Events.dto.EmployeeLoginDto;
import ISR.Vedish_Events.dto.EmployeeUpdateDto;
import ISR.Vedish_Events.model.BookingModel;
import ISR.Vedish_Events.model.CustomerModel;
import ISR.Vedish_Events.model.EmployeeModel;
import ISR.Vedish_Events.model.EventModel;
import ISR.Vedish_Events.model.PaymentModel;
import ISR.Vedish_Events.repository.BookingRepository;
import ISR.Vedish_Events.repository.CustomerRepository;
import ISR.Vedish_Events.repository.EmployeeRepository;
import ISR.Vedish_Events.repository.EventRepository;
import ISR.Vedish_Events.repository.PaymentRepository;
import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private EventRepository eventRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	@GetMapping("/empSignup")
	public String empSignup(Model model) {
		model.addAttribute("insertDto", new EmployeeInsertDto());
		return "EmpSignup";
	}
	
	@PostMapping("/empInsert")
	public String empInsert(Model model,
	        @Valid @ModelAttribute("insertDto") EmployeeInsertDto insertDto,
	        BindingResult result,
	        RedirectAttributes redirectAttributes) {

	    if(result.hasErrors()) {
	        return "EmpSignup";
	    }

	    String ePassword;
	    try {
	        ePassword = AES.encrypt(insertDto.getPassword());
	    }
	    catch (Exception e) {
	        model.addAttribute("res", "Encryption failed");
	        return "EmpSignup";
	    }

	    String res = employeeRepository.insertEmployee(
						            insertDto.getFull_name(),
						            insertDto.getPhone(),
						            insertDto.getEmail(),
						            insertDto.getAddress(),
						            ePassword,
						            insertDto.getRole(),
						            insertDto.getJoin_date());

	    if(res != null &&
	       res.toLowerCase().contains("record created successfully")) {
	        redirectAttributes.addFlashAttribute("res", res);
	        return "redirect:/empSignup";
	    }
	    else {
	        model.addAttribute("res", res);
	        return "EmpSignup";
	    }
	}
	
	@GetMapping("/empSignin")
	public String empSignin(Model model) {
		model.addAttribute("loginDto", new EmployeeLoginDto());
		return "EmpSignin";
	}
	
	@PostMapping("/empLogin")
	public String empLogin(Model model,
			@Valid @ModelAttribute("loginDto") EmployeeLoginDto loginDto,
			BindingResult result,HttpSession session) {
		
		if(result.hasErrors()) {
			return  "EmpSignin";
		}
		
		String ePassword;
		try {
			ePassword = AES.encrypt(loginDto.getPassword());
		}
		 catch (Exception e) {
		        model.addAttribute("error", "Password encryption failed");
		        return "EmpSignin";
		    }
		
		Map<String, String> res = employeeRepository.loginEmployee(loginDto.getEmail(), ePassword);
		
		 System.out.println("ROLE : " + res.get("role"));
	      System.out.println("EMAIL : " + loginDto.getEmail());
		
		  if (res != null &&
			        res.get("result") != null &&
			        res.get("result").equalsIgnoreCase("LOGIN SUCCESSFULLY")) {
			  
			  String role = res.get("role");
			  String email = loginDto.getEmail();

			  if (!"ADMIN".equalsIgnoreCase(role) ||
			          !email.endsWith(".a@gmail.com")) {

			      model.addAttribute("res",
			              "Only admin email accounts can login");
			      
			     
			      return "EmpSignin";
			  }
			    	
			  session.setAttribute("employeeEmail", loginDto.getEmail());
			  session.setAttribute("employeeName", res.get("full_name"));

			        return "redirect:/empDashboard";
			    }
		model.addAttribute("res", "Invalid Email or Password");
		model.addAttribute("loginDto", loginDto);
		model.addAttribute("loginDto", new EmployeeLoginDto());
		return  "EmpSignin";
	}
	
	@GetMapping("/empDashboard")
	public String empDashboard() {		    
		return "EmpDashboard";
	}
	
	@GetMapping("/reportDashboard")
	public String reportDashboard(Model model) {
		List<BookingModel> bookingList = bookingRepository.getAllBooking();
		 model.addAttribute("bookingList", bookingList);
		 
		 List<EventModel> arrangementList = eventRepository.getAllEvent();
		 model.addAttribute("arrangementList", arrangementList);
		 
		 List<CustomerModel> cusList = customerRepository.getAllCustomer();
		 model.addAttribute("cusList", cusList);
		 
		 List<PaymentModel> payList = paymentRepository.getAllPayment();
		 model.addAttribute("payList", payList);
		 
		return "ReportDashboard";
	}
	
	@GetMapping("/empLogout")
	public String logout(HttpSession session) {
	    session.invalidate(); 
	    return "redirect:/empSignin";
	}
	
	@GetMapping("/empReset")
	public String empReset(Model model) {
		model.addAttribute("getidDto", new EmployeeGetidDto());
		model.addAttribute("updateDto", new EmployeeUpdateDto());
		return "EmpReset";
	}
	
	@PostMapping("/empSearch")
	public String empSearch(Model model,
			@Valid @ModelAttribute("getidDto") EmployeeGetidDto getidDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new EmployeeUpdateDto());
			return "EmpReset";
		}
		
		try {
			List<EmployeeModel> employees = employeeRepository.getidEmployee(getidDto.getEmp_id());
			  if(employees==null || employees.isEmpty()) {
				  redirectAttributes.addFlashAttribute("res", "This id is not found");
				  return "redirect:/empReset";
			  }
			  
			  EmployeeModel employee = employees.get(0);
			  EmployeeUpdateDto updateDto = new EmployeeUpdateDto();
			  updateDto.setEmp_id(employee.getEmp_id());
			  updateDto.setFull_name(employee.getFull_name());
			  updateDto.setPhone(employee.getPhone());
			  updateDto.setEmail(employee.getEmail());
			  updateDto.setAddress(employee.getAddress());
			  updateDto.setPassword(employee.getPassword());
			  updateDto.setRole(employee.getRole());
			  updateDto.setJoin_date(employee.getJoin_date());
			
			  model.addAttribute("updateDto", updateDto);
			  model.addAttribute("res", "employee found successfully.");
			return "EmpReset";
		}
		catch(Exception e) {
			 e.printStackTrace();
			 model.addAttribute("getidDto", new EmployeeGetidDto());
			 model.addAttribute("updateDto", new EmployeeUpdateDto());
		     model.addAttribute("res", "Search failed.");
			return "EmpReset";
		}		
	}
	
	@PostMapping("/empUpdate")
	public String empUpdate(Model model,
			@Valid @ModelAttribute("updateDto") EmployeeUpdateDto updateDto,
			BindingResult result, RedirectAttributes redirectAttributes ) {
		
		if(result.hasErrors()) {
			model.addAttribute("getidDto", new EmployeeGetidDto());
		}
		
		try {
	        String ePassword = AES.encrypt(updateDto.getPassword());
	        updateDto.setPassword(ePassword);

	    } catch (Exception e) {
	        model.addAttribute("res", "Encryption failed");
	        model.addAttribute("getidDto", new EmployeeGetidDto());
	        return "EmpReset";
	    }

		    
		try {
			String res = employeeRepository.updateEmployee(updateDto);
			 redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/empReset";
		}
		 catch (Exception e) {
		        e.printStackTrace();
		        model.addAttribute("res", "Update failed.");
		        model.addAttribute("updateDto", updateDto);
		        model.addAttribute("getidDto", new EmployeeGetidDto());
		        return "EmpReset";
		    }
	}
	
	@PostMapping("/empDelete")
	public String empDelete( Model model,
	        @RequestParam("emp_id") String emp_id,
	        RedirectAttributes redirectAttributes) {

	    try {
	        String res = employeeRepository.deleteEmployee(emp_id);
	        redirectAttributes.addFlashAttribute("res", res);
	        return "redirect:/empReset";

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        model.addAttribute("getidDto", new EmployeeGetidDto());
	        model.addAttribute("updateDto", new EmployeeUpdateDto());
	        return "EmpReset";
	    }
	}
	
}

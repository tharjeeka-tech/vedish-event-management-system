package ISR.Vedish_Events.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home() {
		
		return "home";
	}
	
	@GetMapping("/weddingPackage")
	public String wedding() {
		
		return "weddingPackage";
	}
	
	@GetMapping("/birthdayPackage")
	public String birthday() {
		
		return "birthdayPackage";
	}
	
	@GetMapping("/dancePackage")
	public String dance() {
		
		return "dancePackage";
	}
	
	@GetMapping("/singingPackage")
	public String singing() {
		
		return "singingPackage";
	}
	
	@GetMapping("/bangledayPackage")
	public String bangleday() {
		
		return "bangledayPackage";
	}
	
	@GetMapping("/homePackage")
	public String homePackage() {
		
		return "homePackage";
	}
	

	@GetMapping("/djPackage")
	public String djPackage() {
		
		return "djPackage";
	}

	@GetMapping("/specialPackage")
	public String specialPackage() {
		
		return "specialPackage";
	}

}

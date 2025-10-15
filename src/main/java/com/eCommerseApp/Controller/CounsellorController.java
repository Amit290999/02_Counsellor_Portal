package com.eCommerseApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.eCommerseApp.Dto.DashboardResponseDto;
import com.eCommerseApp.Entity.Counsellor;
import com.eCommerseApp.Service.CounsellorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
public class CounsellorController {

	@Autowired
	private CounsellorService counsellorService;

    
	@GetMapping("/")
	public String index(Model model) {
		
		model.addAttribute("counsellor",new Counsellor());
		
		return "index";
	}
	
	
	@PostMapping("/login")
	public String handleLogin(@ModelAttribute("counsellor") Counsellor counsellor, Model model, HttpServletRequest req) {
		
		Counsellor c = counsellorService.login(counsellor.getEmail(), counsellor.getPwd());
		if(c == null) {
			model.addAttribute("emsg", "Invalid Credentials");
			return "index";
		}else {
			HttpSession session = req.getSession(true);
			session.setAttribute("CID", c.getCounsellorId());
			return "redirect:/dashboard";
		}
		
	}
	
	@GetMapping("/login")
	public String showLoginPage(Model model) {
	    model.addAttribute("counsellor", new Counsellor());
	    return "index"; // Or your login page template
	}

	
	
	
	@GetMapping("/register")
	public String register(Model model) {
		
		model.addAttribute("counsellor", new Counsellor());
		return "register";
	}
	
	
	
	@PostMapping("/register")
	public String handleRegistration(Counsellor counsellor ,Model model) {
		
		boolean register = counsellorService.register(counsellor);
		if(register) {
			model.addAttribute("smsg", "Registration Success");
			 return "redirect:/registration-success";
		}else {
			model.addAttribute("emsg", "Registration Failed");
		}
		return "register";
	}
	
	@GetMapping("/registration-success")
	public String registrationSuccess() {
	    return "registration-success"; // Thymeleaf page
	}
	
	@GetMapping("/dashboard")
	public String dashboard(Model model, HttpServletRequest req) {

		HttpSession session = req.getSession(false);
		Integer counsellorId = (Integer) session.getAttribute("CID");

		DashboardResponseDto dashboardInfoObj = counsellorService.getDashboardResponseDto(counsellorId);
		model.addAttribute("dashboardInfo", dashboardInfoObj);

		return "dashboard";
		
	}
	
	@GetMapping("/Logout")
	public String logout(HttpServletRequest req) 
	{
			HttpSession session =req.getSession(false);
		
			session.invalidate();
	
			return "redirect:/";
	}

	
}

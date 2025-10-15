package com.eCommerseApp.Controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.eCommerseApp.Dto.EnqFilterRequestDto;
import com.eCommerseApp.Dto.EnquiryDto;
import com.eCommerseApp.Entity.Enquiry;
import com.eCommerseApp.Service.EnquiryService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;



@Controller
public class EnquiryController {
		
		@Autowired
		private EnquiryService enqService;
	
		@GetMapping("/enquiry")
		public String loadAddEnqForm(Model model ) {
			
			
			model.addAttribute("enqDto", new EnquiryDto());
			model.addAttribute("courses",enqService.getCourses());
			
			return "add-enq";
		}
	
		@PostMapping("/enquiry")
		public String addEnquiry(@ModelAttribute("enqDto") EnquiryDto enqDto, Model model, HttpServletRequest req) {
			
			HttpSession session = req.getSession(false);
			Integer CounsellorId = (Integer) session.getAttribute("CID");
			 
			boolean isSaved = enqService.insertEnquiry(enqDto, CounsellorId);
		
			if(isSaved) {
				model.addAttribute("smsg", "Enquiry Added");
			} else {
				model.addAttribute("emsg", "Failed to Add Enquiry");
			}
			
			return "add-enq";
		}
		
		@GetMapping("/view-enquiries")
		public String viewEnquiries(Model model, HttpServletRequest req) {
			
			
				HttpSession session = req.getSession(false);
				Integer counsellorId = (Integer) session.getAttribute("CID");
			
				List<Enquiry> enqsList = enqService.getAllEnquiry(counsellorId);
				
				model.addAttribute("filter", new EnqFilterRequestDto());
				model.addAttribute("courses", enqService.getCourses());
				
				model.addAttribute("enqs",enqsList);
				return "view-enqs";
				
		}

		@PostMapping("/filter-enquiry")
		public String filterEnqs(@ModelAttribute("filter") EnqFilterRequestDto filter, Model model, HttpServletRequest req) {
			
			HttpSession session = req.getSession(false);
			Integer counsellorId = (Integer) session.getAttribute("CID");
			
			List<Enquiry> enqsList = enqService.getEnquiriesWithFilter(filter, counsellorId);
			
			model.addAttribute("courses", enqService.getCourses());
			
			model.addAttribute("enqs",enqsList);
			return "view-enqs";
			
		}
		
		@GetMapping("/editEnq")
		public String editEnquiry(@RequestParam("enqId") Integer enqId, Model model ) {
			
			Enquiry enquiry = enqService.getEnquiry(enqId);
			
			EnquiryDto enqDtoObj = new EnquiryDto();
			BeanUtils.copyProperties(enquiry, enqDtoObj);
			enqDtoObj.setCourseId(enquiry.getCourse().getCourseId());
			
			model.addAttribute("enqDto", enqDtoObj);
			model.addAttribute("courses",enqService.getCourses());
			
			return "add-enq";
		}
		
		@GetMapping("/deleteEnq/{enquiryId}")
		public String deleteEnquiry(@PathVariable Integer enquiryId) {
			
			enqService.deleteEnquiry(enquiryId);
			
			return "redirect:/view-enquiries";
			
		}
		
		// Search Enquiries
	    @GetMapping("/search-enquiries")
	    public String searchEnquiries(@RequestParam("keyword") String keyword, Model model, HttpServletRequest req) {
	        HttpSession session = req.getSession(false);
	        Integer counsellorId = (Integer) session.getAttribute("CID");

	        List<Enquiry> results = enqService.searchEnquiries(keyword, counsellorId);

	        model.addAttribute("enqs", results);
	        model.addAttribute("filter", new EnqFilterRequestDto());
	        model.addAttribute("courses", enqService.getCourses());

	        return "view-enqs";
	    }
		
		
}

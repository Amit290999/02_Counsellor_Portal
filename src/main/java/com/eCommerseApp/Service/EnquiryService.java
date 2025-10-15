package com.eCommerseApp.Service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.eCommerseApp.Dto.EnqFilterRequestDto;
import com.eCommerseApp.Dto.EnquiryDto;
import com.eCommerseApp.Entity.Course;
import com.eCommerseApp.Entity.Enquiry;


@Service
public interface EnquiryService {
	
	public List<Course> getCourses();
	
	boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);
	List<Enquiry> getAllEnquiry(Integer counsellorId);
	List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId);
	Enquiry getEnquiry(Integer enquiryId);
	boolean updateEnquiry(EnquiryDto enquiryDto);
	
	void deleteEnquiry(Integer enquiryId);
	
	 List<Enquiry> searchEnquiries(String keyword, Integer counsellorId);
	
}

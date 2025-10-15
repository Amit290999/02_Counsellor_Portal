package com.eCommerseApp.ServiceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.eCommerseApp.Dto.EnqFilterRequestDto;
import com.eCommerseApp.Dto.EnquiryDto;
import com.eCommerseApp.Entity.Counsellor;
import com.eCommerseApp.Entity.Course;
import com.eCommerseApp.Entity.Enquiry;
import com.eCommerseApp.Repository.CounsellorRepository;
import com.eCommerseApp.Repository.CourseRepository;
import com.eCommerseApp.Repository.EnquiryRepository;
import com.eCommerseApp.Service.EnquiryService;


@Service
public class EnquiryServiceImpl implements EnquiryService{

	@Autowired
	private EnquiryRepository enqRepo;
	
	@Autowired
	private CounsellorRepository counsellorRepo;

	@Autowired
	private CourseRepository courseRepo;
		
	@Override
	public boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId) {

		Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
		Course couse = courseRepo.findById(enquiryDto.getCourseId()).orElseThrow();
		
		Enquiry enq = new Enquiry();
		
		BeanUtils.copyProperties(enquiryDto, enq);
		
		enq.setCourse(couse);
		enq.setCounsellor(counsellor);
		
		Enquiry savedEnq = enqRepo.save(enq);
		
		return savedEnq.getEnquiryId() != null;
	}

	@Override
	public List<Enquiry> getAllEnquiry(Integer counsellorId) {

		return enqRepo.findByCounsellorCounsellorId(counsellorId);
	}

	@Override
	public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId) {
		
			Enquiry enq = new Enquiry();
			
			Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
			enq.setCounsellor(counsellor);
			
			if(filterDto.getClassMode()!=null && !"".equals(filterDto.getClassMode())) {
				enq.setClassMode(filterDto.getClassMode());
			} 
			if(filterDto.getCourseId()!=null && filterDto.getCourseId()>0) {
				Course course = courseRepo.findById(filterDto.getCourseId()).orElseThrow();
				enq.setCourse(course);
			}
			if(filterDto.getEnquiryStatus()!=null && !"".equals(filterDto.getEnquiryStatus())) {
				enq.setEnquiryStatus(filterDto.getEnquiryStatus());
			}
					
		return enqRepo.findAll(Example.of(enq));
	}

	@Override
	public Enquiry getEnquiry(Integer enquiryId) {
		
		return enqRepo.findById(enquiryId).orElseThrow();
	}

	@Override
	public boolean updateEnquiry(EnquiryDto enquiryDto) {
		Optional<Enquiry> byId = enqRepo.findById(enquiryDto.getEnquiryId());
		
		if(byId.isPresent()) {
			Enquiry enquiry = byId.get();
			enquiry.setEnquiryStatus(enquiryDto.getEnquiryStatus());
			enqRepo.save(enquiry);
			return true;
		}
		
		return false;
	}
	
	@Override
	public List<Course> getCourses(){
		return courseRepo.findAll();
	}

	@Override
	public void deleteEnquiry(Integer enquiryId) {
		 if (enqRepo.existsById(enquiryId)) {
			 enqRepo.deleteById(enquiryId);
	        } else {
	            throw new RuntimeException("Enquiry not found with ID: " + enquiryId);
	        }
		
	}
	
	 @Override
	    public List<Enquiry> searchEnquiries(String keyword, Integer counsellorId) {
	        List<Enquiry> enqs = enqRepo.findByCounsellorCounsellorId(counsellorId);
	        if (keyword != null && !keyword.isEmpty()) {
	            enqs = enqs.stream()
	                    .filter(e -> e.getStudentName().toLowerCase().contains(keyword.toLowerCase())
	                              || e.getStudentPhNo().contains(keyword))
	                    .collect(Collectors.toList());
	        }
	        return enqs;
	    }
	
	
}

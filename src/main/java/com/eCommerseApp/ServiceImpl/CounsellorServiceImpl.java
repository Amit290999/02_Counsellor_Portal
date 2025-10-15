package com.eCommerseApp.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eCommerseApp.Dto.DashboardResponseDto;
import com.eCommerseApp.Entity.Counsellor;
import com.eCommerseApp.Entity.Enquiry;
import com.eCommerseApp.Repository.CounsellorRepository;
import com.eCommerseApp.Repository.EnquiryRepository;
import com.eCommerseApp.Service.CounsellorService;

@Service
public class CounsellorServiceImpl implements CounsellorService {

	
	@Autowired
	public CounsellorRepository counsellorRepo;
	
	@Autowired
	private EnquiryRepository EnqRepo;

   
	@Override
	public Counsellor login(String email, String pwd) {
		
		return counsellorRepo.findByEmailAndPwd(email, pwd);
	}

	@Override
	public boolean register(Counsellor counsellor) {
			Counsellor saveCounsellor = counsellorRepo.save(counsellor);
			
		return saveCounsellor.getCounsellorId()!=null;
	}

	@Override
	public DashboardResponseDto getDashboardResponseDto(Integer counsellorId) {
		
		List<Enquiry> enqsList = EnqRepo.findByCounsellorCounsellorId(counsellorId);
		
		int totalCnt = enqsList.size();
		
		if(totalCnt == 0) {
			return new DashboardResponseDto();
		}
		
		int openCnt = enqsList.stream()
				.filter(e -> e.getEnquiryStatus().equals("OPEN"))
				.collect(Collectors.toList())
				.size();
		
		int enrolledCnt = enqsList.stream()
				.filter(e -> e.getEnquiryStatus().equals("ENROLLED"))
				.collect(Collectors.toList())
				.size();
		
		int lostCnt = enqsList.stream()
				.filter(e -> e.getEnquiryStatus().equals("LOST"))
				.collect(Collectors.toList())
				.size();
		
		
		DashboardResponseDto responseDto = new DashboardResponseDto();
		responseDto.setTotalEnqs(totalCnt);
		responseDto.setEnrollEnqs(enrolledCnt);
		responseDto.setOpenEnqs(openCnt);
		responseDto.setLostEnqs(lostCnt);
		
		
				
		return responseDto;
	}
		
		
		
		
}

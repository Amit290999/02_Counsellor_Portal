package com.eCommerseApp.Service;


import com.eCommerseApp.Dto.DashboardResponseDto;
import com.eCommerseApp.Entity.Counsellor;

public interface CounsellorService {
	
	
	 public Counsellor login(String email, String pwd);
	 public boolean register(Counsellor counsellor);
	 public DashboardResponseDto getDashboardResponseDto(Integer counsellorId);


		
}

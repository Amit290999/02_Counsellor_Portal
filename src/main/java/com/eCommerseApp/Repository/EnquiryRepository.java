package com.eCommerseApp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Service;

import com.eCommerseApp.Entity.Enquiry;

@Service
public interface EnquiryRepository extends JpaRepository<Enquiry, Integer>{

	
	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);
	
}

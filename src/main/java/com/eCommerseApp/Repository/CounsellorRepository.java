package com.eCommerseApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eCommerseApp.Entity.Counsellor;


public interface CounsellorRepository extends JpaRepository<Counsellor, Integer>{

	
	public Counsellor findByEmailAndPwd(String email, String pwd);

	
}

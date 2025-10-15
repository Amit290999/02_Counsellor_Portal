package com.eCommerseApp.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Counsellor {
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer counsellorId;
		
		private String name;
		
		
		private String email;
		
		private String pwd;
		
		private Long phNo;
			
		
		
		public Integer getCounsellorId() {
			return counsellorId;
		}

		public void setCounsellorId(Integer counsellorId) {
			this.counsellorId = counsellorId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPwd() {
			return pwd;
		}

		public void setPwd(String pwd) {
			this.pwd = pwd;
		}

		public Long getPhNo() {
			return phNo;
		}

		public void setPhNo(Long phNo) {
			this.phNo = phNo;
		}
		
		

		@CreationTimestamp
		private LocalDateTime created_At;
		
		@UpdateTimestamp
		private LocalDateTime updated_At;
		
}

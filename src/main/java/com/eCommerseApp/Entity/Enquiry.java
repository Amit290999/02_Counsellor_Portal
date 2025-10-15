package com.eCommerseApp.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Enquiry {
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer enquiryId;
		
		private String studentName;
		
		private String studentPhNo;
		
		private String classMode;
		
		private String enquiryStatus;
		
		@ManyToOne
		@JoinColumn(name ="course_id")
		private Course course; 
		
		
		@ManyToOne
		@JoinColumn(name = "counsellor_id")
		private Counsellor counsellor;
		
		@CreationTimestamp
		private LocalDateTime createdAt;
	
		@UpdateTimestamp
		private LocalDateTime updatedAt;

		
		
		
		
		public Integer getEnquiryId() {
			return enquiryId;
		}

		public void setEnquiryId(Integer enquiryId) {
			this.enquiryId = enquiryId;
		}

		public String getStudentName() {
			return studentName;
		}

		public void setStudentName(String studentName) {
			this.studentName = studentName;
		}

		public String getStudentPhNo() {
			return studentPhNo;
		}

		public void setStudentPhNo(String studentPhNo) {
			this.studentPhNo = studentPhNo;
		}

		public String getClassMode() {
			return classMode;
		}

		public void setClassMode(String classMode) {
			this.classMode = classMode;
		}

		public String getEnquiryStatus() {
			return enquiryStatus;
		}

		public void setEnquiryStatus(String enquiryStatus) {
			this.enquiryStatus = enquiryStatus;
		}

		public Course getCourse() {
			return course;
		}

		public void setCourse(Course course) {
			this.course = course;
		}

		public Counsellor getCounsellor() {
			return counsellor;
		}

		public void setCounsellor(Counsellor counsellor) {
			this.counsellor = counsellor;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		public LocalDateTime getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(LocalDateTime updatedAt) {
			this.updatedAt = updatedAt;
		}

		
		
		
		
		
	
}

package com.eCommerseApp.Dto;

import lombok.Data;

@Data
public class EnquiryDto {
		
		private Integer enquiryId;
		
		private String studentName;
		
		private String studentPhNo;
		
		private String classMode;
		
		private String enquiryStatus;
		
		private Integer courseId;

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

		public Integer getCourseId() {
			return courseId;
		}

		public void setCourseId(Integer courseId) {
			this.courseId = courseId;
		}
		
		
		

		
		
}

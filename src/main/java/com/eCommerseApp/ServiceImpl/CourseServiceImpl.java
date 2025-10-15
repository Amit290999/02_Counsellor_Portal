package com.eCommerseApp.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eCommerseApp.Entity.Course;
import com.eCommerseApp.Repository.CourseRepository;
import com.eCommerseApp.Service.CourseService;

@Service
public class CourseServiceImpl implements CourseService{

	private CourseRepository courseRepo;
	
	@Override
	public List<Course> getCourses() {
		
		return courseRepo.findAll();
	}

}

package com.eCommerseApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eCommerseApp.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}

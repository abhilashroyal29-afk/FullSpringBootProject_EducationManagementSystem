package com.example.demo.serviceimpl;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Trainer;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.service.CourseService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TrainerRepository trainerRepository;

	@Override
	public ResponseEntity<?> createOrUpdateCourse(CourseDto coursedto) {
		log.info("Create/Update Course Request Recieved");
		
		CourseDto response = new CourseDto();
		Long courseId = coursedto.getCourseId();
		Trainer trainer = trainerRepository.findById(coursedto.getTrainerId()).orElse(null);
		
		if(trainer==null) {
			throw new ResourceNotFoundException("Trainer Id is Not Found");
			
		}
		if(courseId==null) {
			Course course = new Course();
			course.setCourseName(coursedto.getCourseName());
			course.setDuration(coursedto.getDuration());
			course.setTrainer(trainer);
			Course saveCourse = courseRepository.save(course);
			
			response.setCourseId(saveCourse.getCourseId());
			response.setCourseName(saveCourse.getCourseName());
			response.setDuration(saveCourse.getDuration());
			response.setTrainerId(saveCourse.getTrainer().getTrainerId());
			log.info("Course Saved Sucessfully");
			return new ResponseEntity<>(response,HttpStatus.CREATED);
		}else {
			Course existCourse = courseRepository.findById(courseId).orElse(null);
			
			if(existCourse==null) {
				throw new ResourceNotFoundException("Course Id Not Found");
			}
			existCourse.setCourseName(coursedto.getCourseName());
			existCourse.setDuration(coursedto.getDuration());
			existCourse.setTrainer(trainer);
			Course updateCourse = courseRepository.save(existCourse);
			response.setCourseId(updateCourse.getCourseId());
			response.setCourseName(updateCourse.getCourseName());
			response.setDuration(updateCourse.getDuration());
			response.setTrainerId(updateCourse.getTrainer().getTrainerId());
			return new ResponseEntity<>(response,HttpStatus.OK);
		
		}
		
	}

	@Override
	public ResponseEntity<?> getAllCourses() {
		log.info("Fetching All Courses");
		List<Course> courses = courseRepository.findAll();
		if(courses.isEmpty()) {
			throw new ResourceNotFoundException("No course Found");
		}
		
		return new ResponseEntity<>(courses,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getCourseById(Long courseId) {
		log.info("Fetching Course By Id : {}",courseId);

	    Course course = courseRepository.findById(courseId)
	            .orElse(null);

	    if (course == null) {
	        throw new ResourceNotFoundException("Course Id Not Found");
	    }

	    CourseDto response = new CourseDto();

	    response.setCourseId(course.getCourseId());
	    response.setCourseName(course.getCourseName());
	    response.setDuration(course.getDuration());
	    response.setTrainerId(course.getTrainer().getTrainerId());

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}

	
	

	@Override
	public ResponseEntity<?> deleteCourse(Long courseId) {
		log.info("Deleting Course Id : {}",courseId);

	    Course course = courseRepository.findById(courseId)
	            .orElse(null);

	    if (course == null) {
	        throw new ResourceNotFoundException("Course Id Not Found");
	    }

	    courseRepository.delete(course);

	    return new ResponseEntity<>("Course Deleted Successfully",
	            HttpStatus.OK);
	}
	@Override
	public List<Course> getCourseByName(String courseName) {
	    return courseRepository.findByCourseName(courseName);
	}

	@Override
	public List<Course> getCourseByDuration(String duration) {
	    return courseRepository.findByDuration(duration);
	}

	@Override
	public List<Course> getCourseByTrainer(Trainer trainer) {
	    return courseRepository.findByTrainer(trainer);
	}

	

	

    
}
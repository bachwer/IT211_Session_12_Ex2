package org.example.ex2.service;


import org.example.ex2.dto.CourseCreateDto;
import org.example.ex2.entity.Course;
import org.example.ex2.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;


    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }


    public Course createCourse(CourseCreateDto courseCreateDto){

        Course course = Course.builder()
                .courseName(courseCreateDto.getCourseName())
                .durationHouse(courseCreateDto.getDurationHouse())
                .fee(courseCreateDto.getFee())
                .instructor(courseCreateDto.getInstructor())
                .build();



        return courseRepository.save(course);
    }

    public Course findById(Long id){

        return courseRepository.findById(id).orElse(null);

    }


    public Course updateCourse(Long id, CourseCreateDto courseCreateDto){

        Course course = findById(id);
        if(course == null){
            throw new IllegalArgumentException("hi");
        }

        course.setCourseName(courseCreateDto.getCourseName());
        course.setInstructor(courseCreateDto.getCourseName());
        course.setDurationHouse(courseCreateDto.getDurationHouse());
        course.setFee(courseCreateDto.getFee());

        return courseRepository.save(course);
    }


    public void deleteCourse(Long id){
        Course course = findById(id);
        if(course == null){
            throw new IllegalArgumentException("hi");
        }
        courseRepository.delete(course);
    }


}

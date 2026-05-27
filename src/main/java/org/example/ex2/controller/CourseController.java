package org.example.ex2.controller;


import jakarta.validation.Valid;
import lombok.Data;
import org.example.ex2.dto.CourseCreateDto;
import org.example.ex2.entity.Course;
import org.example.ex2.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {


    @Autowired
    private final CourseService service;

    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);
    public CourseController(CourseService service) {
        this.service = service;
    }


    @GetMapping
    public ResponseEntity<?> getAllCourse(){

        logger.info("Request GET /api/courses");

        try {

            List<Course> courses = service.getAllCourse();

            return ResponseEntity.ok(courses);

        } catch (RuntimeException e) {

            logger.error("Lỗi khi lấy danh sách Course", e);

            return ResponseEntity

                    .badRequest()

                    .body(e.getMessage());

        }
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@Valid @PathVariable Long id){

        logger.info("Request GET /api/courses/{}", id);


       try{

           Course course =   service.findById(id);
           if(course == null){
               return ResponseEntity.notFound().build();
           }

           return ResponseEntity.ok(course);
       }catch (RuntimeException e){
           logger.error("Lỗi khi lấy Course theo id", e);
           return ResponseEntity.badRequest().body(e.getMessage());
       }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody CourseCreateDto courseCreateDto){
        try{

            logger.info("Request Post /api/courses/");
            Course course = service.createCourse(courseCreateDto);

            if(course == null){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(course);
        }catch (RuntimeException e){
            logger.error("Lỗi khi lấy Course theo id", e);
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@Valid @PathVariable Long id, @RequestBody CourseCreateDto courseCreateDto){
       try {

           Course course =  service.updateCourse(id, courseCreateDto);
           if(course == null){
               return ResponseEntity.notFound().build();
           }

           return ResponseEntity.ok(course);

       }catch (RuntimeException e){
           logger.error("Lỗi", e);
           return ResponseEntity.badRequest().build();
       }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@Valid @PathVariable Long id){
      try {
          service.deleteCourse(id);
          return  ResponseEntity.noContent().build();

      }catch (RuntimeException e){
          logger.error("Lỗi", e);
          return ResponseEntity.badRequest().build();
      }
    }

}

package com.example.__Hort_Soknika_PVH_Spring_Homework002.controller;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Course;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.CourseRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.response.ApiResponse;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size) {
        return courseService.getAllCourses(page,size);
    }
    @GetMapping("/{course-id}")
    public Course getCourseById(@PathVariable("course-id") Long courseId){
      return courseService.getCourseById(courseId);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> saveCourse(@RequestBody CourseRequest request){
        ApiResponse<Course> apiResponse = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("success")
                .payload(courseService.saveCourse(request))
                .timestamp(Instant.now())
                .build();
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Long courseId, @RequestBody CourseRequest request){
        ApiResponse<Course> apiResponse = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Update course successfully")
                .payload(courseService.updateCourseById(courseId,request))
                .timestamp(Instant.now())
                .build();
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }
    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable("course-id") Long courseId){
        ApiResponse<Course> apiResponse = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Deleted course successfully")
              //  .payload(courseService.deleteCourseById(courseId)
                .timestamp(Instant.now())
                .build();
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }


}

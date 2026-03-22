package com.example.__Hort_Soknika_PVH_Spring_Homework002.service.impl;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Course;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.CourseRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.response.StudentCourseResponse;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.CourseRepository;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;


    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourseByStudentId(Long id) {
        return courseRepository.getAllCourseByStudentId(id);
    }

    @Override
    public StudentCourseResponse getStudentCourse(Long courseId) {
        return null;
    }

    @Override
    public List<Course> getAllCourses(Integer page, Integer size) {
          Integer offset = size * (page -1 );
        return courseRepository.getAllCourse(offset,size);
    }

    @Override
    public Course getCourseById(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Course saveCourse(CourseRequest request) {


        return courseRepository.saveCourse(request);
    }

    @Override
    public Course updateCourseById(Long courseId, CourseRequest request) {
        return courseRepository.updateCourseById(courseId,request);
    }

    @Override
    public void deleteCourseById(Long courseId) {
        courseRepository.deleteEnrollmentsByCourseId(courseId);   // delete join table first
        courseRepository.deleteCourseById(courseId);

    }
}

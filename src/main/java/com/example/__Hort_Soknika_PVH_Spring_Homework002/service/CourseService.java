package com.example.__Hort_Soknika_PVH_Spring_Homework002.service;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Course;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.CourseRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.response.StudentCourseResponse;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourseByStudentId(Long id);

    StudentCourseResponse getStudentCourse(Long courseId);

    List<Course> getAllCourses(Integer page, Integer size);

    Course getCourseById(Long courseId);

    Course saveCourse(CourseRequest request);

    Course updateCourseById(Long courseId, CourseRequest request);

    void deleteCourseById(Long courseId);
}

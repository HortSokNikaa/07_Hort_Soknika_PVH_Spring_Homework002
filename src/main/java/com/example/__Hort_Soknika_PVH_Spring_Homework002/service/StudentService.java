package com.example.__Hort_Soknika_PVH_Spring_Homework002.service;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Student;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.StudentRequest;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface StudentService {
     List<Student> getAllStudents(Integer page, Integer size);

    Student getStudentById(Long studentId);

    Student saveStudent(StudentRequest request);

    Student updateStudentById(Long studentId, StudentRequest request);

    void deleteStudentById(Long studentId);
}

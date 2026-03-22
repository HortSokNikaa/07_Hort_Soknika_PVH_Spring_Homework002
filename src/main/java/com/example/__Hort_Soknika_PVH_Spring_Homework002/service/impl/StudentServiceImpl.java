package com.example.__Hort_Soknika_PVH_Spring_Homework002.service.impl;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Student;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.StudentRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.StudentCourseRepository;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.StudentRepository;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.StudentService;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, StudentCourseRepository studentCourseRepository) {

        this.studentRepository = studentRepository;
        this.studentCourseRepository = studentCourseRepository;
    }

    @Override
    public List<Student> getAllStudents(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return studentRepository.getAllStudents(offset,size);
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Student saveStudent(StudentRequest studentRequest) {
        Student student = studentRepository.saveStudent(studentRequest);
        for(Long courseId:studentRequest.getCourseId()){
            studentCourseRepository.saveStudentCourse(student.getStudentId(),courseId);
        }
        return getStudentById(student.getStudentId());
    }

    @Override
    public Student updateStudentById(Long studentId, StudentRequest request) {
        return studentRepository.updateStudentById(studentId,request);
    }

    @Override
    public void deleteStudentById(Long studentId) {
        studentCourseRepository.deleteStudentCourse(studentId);
        studentRepository.deleteByStudentId(studentId);

    }
}

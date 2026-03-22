package com.example.__Hort_Soknika_PVH_Spring_Homework002.controller;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Student;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.StudentRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.response.ApiResponse;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.CourseService;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {
   // private final CourseService courseService;
    private final StudentService studentService;


    public StudentController( StudentService studentService) {

        this.studentService = studentService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents(@RequestParam(defaultValue = "1")Integer page, @RequestParam(defaultValue = "10") Integer size){
       List<Student> students= studentService.getAllStudents(page,size);
       ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder()
                .success(true)
                .status(HttpStatus.CREATED)
                .message("Fetch student successfully")
                .payload(students)
                .timestamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }
    @GetMapping("/{student-id}")
    public Student getStudentById(@PathVariable("student-id") Long studentId){
        return studentService.getStudentById(studentId);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody StudentRequest request){
        ApiResponse<Student> apiResponse = ApiResponse.<Student>builder()
                .success(true)
                .status(HttpStatus.CREATED)
                .message("Success")
                .payload(studentService.saveStudent(request))
                .timestamp(Instant.now())
                .build();
        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }
    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateStudentById(@PathVariable("student-id") Long studentId,@RequestBody StudentRequest request){
        ApiResponse<Student> apiResponse = ApiResponse.<Student>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Update student successfully")
                .payload(studentService.updateStudentById(studentId,request))
                .timestamp(Instant.now())
                .build();
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }
    @DeleteMapping("/{student-id}")
    public String deleteStudentById(@PathVariable("student-id")Long studentId){
        studentService.deleteStudentById(studentId);
                return "Student deleted successfully";
    }

}

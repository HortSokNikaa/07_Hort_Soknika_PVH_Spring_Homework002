package com.example.__Hort_Soknika_PVH_Spring_Homework002.model.response;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.CourseRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentCourseResponse {
    private Long studentId;
    private String studentName;
    private List<CourseRequest> courses;
}

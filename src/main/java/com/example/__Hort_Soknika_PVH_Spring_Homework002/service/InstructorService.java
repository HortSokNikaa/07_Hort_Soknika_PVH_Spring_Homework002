package com.example.__Hort_Soknika_PVH_Spring_Homework002.service;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Instructor;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.InstructorRequest;

import java.util.List;

public interface InstructorService {
    List<Instructor> getAllInstructors(Integer page, Integer size);


    Instructor getInstructorById(Long instructorId);


    Instructor saveInstructor(InstructorRequest request);

    Instructor updateInstructorById(Long instructorId, InstructorRequest request);

    Instructor deleteInstructorById(Long instructorId);
}

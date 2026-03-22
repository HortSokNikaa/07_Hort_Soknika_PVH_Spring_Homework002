package com.example.__Hort_Soknika_PVH_Spring_Homework002.service.impl;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Instructor;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.InstructorRequest;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.InstructorRepository;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {
 private final InstructorRepository instructorRepository;
// private final CourseRepository courseRepository;



    @Override
    public List<Instructor> getAllInstructors(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return instructorRepository.getAllInstructors(offset,size);
    }

    @Override
    public Instructor getInstructorById(Long instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructor saveInstructor(InstructorRequest request) {

        return instructorRepository.saveInstructor(request);
    }

    @Override
    public Instructor updateInstructorById(Long instructorId, InstructorRequest request) {
        return instructorRepository.updateInstructorById(instructorId, request);
    }

    @Override
    public Instructor deleteInstructorById(Long instructorId) {

      return    instructorRepository.deleteInstructorById(instructorId);

    }


}

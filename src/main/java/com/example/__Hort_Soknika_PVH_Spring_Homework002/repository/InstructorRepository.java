package com.example.__Hort_Soknika_PVH_Spring_Homework002.repository;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Instructor;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.InstructorRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
        SELECT instructor_id, instructor_name, email
        FROM instructors
        OFFSET #{offset} LIMIT #{size}
    """)
    List<Instructor> getAllInstructors(@Param("offset") Integer offset,
                                       @Param("size") Integer size);

    @Select("""
        SELECT instructor_id, instructor_name, email
        FROM instructors
        WHERE instructor_id = #{instructorId}
    """)
    @ResultMap("instructorMapper")
    Instructor getInstructorById(Long instructorId);

    @Select("""
        INSERT INTO instructors (instructor_name, email)
        VALUES (#{req.instructorName}, #{req.email})
        RETURNING *
    """)
    @ResultMap("instructorMapper")
    Instructor saveInstructor(@Param("req") InstructorRequest request);


    @ResultMap("instructorMapper")
    @Select("""
    Update instructors set instructor_name = #{req.instructorName}, email = #{req.email}
                       where instructor_id = #{instructorId} RETURNING *; 

    """)
    Instructor updateInstructorById(Long instructorId,@Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")

    @Select("""
    DELETE from instructors where instructor_id = #{instructorId}  returning *;
    """)
    Instructor deleteInstructorById(Long instructorId);
}
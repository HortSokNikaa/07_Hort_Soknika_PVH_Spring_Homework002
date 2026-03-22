package com.example.__Hort_Soknika_PVH_Spring_Homework002.repository;


import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface StudentCourseRepository {
    @Insert("""
 INSERT INTO student_course (student_id, course_id) 
 VALUES (#{studentId},#{courseId})
 """)
    void saveStudentCourse(@Param("studentId") Long studentId,
                           @Param("courseId") Long courseId);



    @Delete("""
DELETE from student_course where student_id =#{studentId}
""")
    void deleteStudentCourse(Long studentId);





}

package com.example.__Hort_Soknika_PVH_Spring_Homework002.repository;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Course;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.CourseRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;
@Mapper
public interface CourseRepository {
    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor",column = "instructor_id",
                    one=@One(select = "com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.InstructorRepository.getInstructorById" ))

    })
    @Select("""
    SELECT 
        c.course_id,
        c.course_name,
        c.description,
        c.instructor_id
    FROM student_course sc
    INNER JOIN courses c
        ON c.course_id = sc.course_id
    WHERE sc.student_id = #{id};
""")
    List<Course> getAllCourseByStudentId(Long id);


    @Select("""
    SELECT 
        s.student_id,
        s.student_name,
        c.course_id,
        c.course_name,
        c.description,
        c.instructor_id
    FROM student_course sc
    JOIN students s ON s.student_id = sc.student_id
    JOIN courses c ON c.course_id = sc.course_id
    WHERE s.student_id = #{id};
""")
    List<CourseRequest> getAllCourseRequestByStudentId(Long id);

    @ResultMap("courseMapper")
    @Select("""
    select course_id, course_name, description from courses where course_id = #{courseId}

    """)
    Course getCourseById(Long courseId);

    @ResultMap("courseMapper")
    @Select("""
        SELECT * 
        FROM courses
        OFFSET #{offset} LIMIT #{size}
    """)

    List<Course> getAllCourse(Integer offset, Integer size);

    @ResultMap("courseMapper")
    @Select("""
    INSERT INTO courses (course_name,description,instructor_id) VALUES (default,#{req.courseName},#{req.description},#{req.instructorId}) Returning *;

    """)
    Course saveCourse(@Param("req") CourseRequest request);

    @ResultMap("courseMapper")
    @Select("""
        
            UPDATE courses SET course_name = #{req.courseName}, description = #{req.description},instructor_id = #{req.instructorId} WHERE course_id = #{courseId} RETURNING *;
                          """)
    Course updateCourseById(Long courseId,@Param("req") CourseRequest request);

   @ResultMap("courseMapper")
   @Delete("""
  Delete from courses where course_id = #{courseId}
  """)
    Course deleteCourseById(Long courseId);


//   @Delete("""
//        delete from instructors where instructor_id = #{instructorId}
//    """)
//    int deleteByInstructorId(Long instructorId);
    @Delete("DELETE FROM courses WHERE course_id = #{courseId}")
    void deleteEnrollmentsByCourseId(Long courseId);
}

package com.example.__Hort_Soknika_PVH_Spring_Homework002.repository;

import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.entity.Student;
import com.example.__Hort_Soknika_PVH_Spring_Homework002.model.request.StudentRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentRepository {
    @Results(id = "studentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
         //   @Result(property = "email", column = "email"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "course",column = "student_id",
               many = @Many(select = "com.example.__Hort_Soknika_PVH_Spring_Homework002.repository.CourseRepository.getAllCourseByStudentId"))
    })
    @Select("""
  SELECT student_id, student_name, email, phone_number from students
  OFFSET #{offset} LIMIT #{size}
""")
    List<Student> getAllStudents(@Param("offset") Integer offset,
                                 @Param("size") Integer size);

    @ResultMap("studentMapper")

    @Select("""
select student_id, student_name, email, phone_number from students 
where student_id = #{studentId}
""")
    Student getStudentById(Long studentId);

  //  @ResultMap("studentMapper")
    @Select("""
   INSERT INTO students (student_name, email, phone_number)
   VALUES (#{req.studentName},#{req.email},#{req.phoneNumber})
   RETURNING * ;
   
"""
    )
    Student saveStudent(@Param("req") StudentRequest request);

     @ResultMap("studentMapper")
     @Select("""
  UPDATE  students set student_name = #{req.studentName}, email = #{req.email},phone_number = #{req.phoneNumber}
  where student_id =#{studentId} RETURNING *;
""")
    Student updateStudentById( Long studentId,@Param("req") StudentRequest request);

     @Delete("""
   DELETE from students where student_id = #{studentId}
""")
    void deleteByStudentId(Long studentId);


}
  




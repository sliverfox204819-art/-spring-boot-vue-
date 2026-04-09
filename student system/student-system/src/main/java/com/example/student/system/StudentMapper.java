package com.example.student.system;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface StudentMapper {
    // 【升级】：加入 selected_courses 字段
    @Insert("INSERT INTO student(username, password, real_name, class_id, grade_id, phone, selected_courses) VALUES(#{username}, #{password}, #{realName}, #{classId}, #{gradeId}, #{phone}, #{selectedCourses})")
    void addStudent(Student student);

    @Select("SELECT * FROM student")
    List<Student> getAllStudents();

    @Delete("DELETE FROM student WHERE id = #{id}")
    void deleteStudent(Integer id);

    // 【升级】：加入 selected_courses 字段
    @Update("UPDATE student SET username=#{username}, password=#{password}, real_name=#{realName}, class_id=#{classId}, grade_id=#{gradeId}, phone=#{phone}, selected_courses=#{selectedCourses} WHERE id=#{id}")
    void updateStudent(Student student);

    @Select("SELECT * FROM student WHERE username = #{username} AND password = #{password}")
    Student login(Student student);

    @Select("SELECT count(*) FROM admin WHERE username = #{username} AND password = #{password}")
    int adminLogin(@Param("username") String username, @Param("password") String password);

    @Select("SELECT count(*) FROM teacher WHERE username = #{username} AND password = #{password}")
    int teacherLogin(@Param("username") String username, @Param("password") String password);

    @Delete("DELETE FROM student WHERE grade_id = #{gradeId}")
    void deleteStudentsByGradeId(Integer gradeId);

    @Update("UPDATE student SET password=#{newPassword} WHERE username=#{username}")
    void changePassword(@Param("username") String username, @Param("newPassword") String newPassword);

    @Select("SELECT * FROM student WHERE username = #{username}")
    Student getStudentByUsername(String username);
}